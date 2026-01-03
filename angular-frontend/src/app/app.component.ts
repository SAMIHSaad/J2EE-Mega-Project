import { Component, OnInit } from '@angular/core';
import { KeycloakService } from 'keycloak-angular';
import { KeycloakProfile } from 'keycloak-js';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  standalone: false,
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  title = 'angular-frontend';
  public isLoggedIn = false;
  public userProfile: KeycloakProfile | null = null;

  constructor(public readonly keycloak: KeycloakService) {}

  public async ngOnInit() {
    this.isLoggedIn = await this.keycloak.isLoggedIn();
    if (this.isLoggedIn) {
      this.userProfile = await this.keycloak.loadUserProfile();
      console.log('User Profile:', this.userProfile);
      console.log('User Roles:', this.keycloak.getUserRoles());
    }
  }

  public login() {
    this.keycloak.login();
  }

  public logout() {
    this.keycloak.logout(window.location.origin);
  }

  public hasRole(role: string[]): boolean {
    return this.keycloak.isLoggedIn() && role.some(r => this.keycloak.isUserInRole(r));
  }
}