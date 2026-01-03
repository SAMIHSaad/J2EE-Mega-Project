import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ProductsComponent } from './ui/products/products.component';
import { CustomersComponent } from './ui/customers/customers.component';
import { OrdersComponent } from './ui/orders/orders.component';
import { OrderDetailsComponent } from './ui/orders/order-details/order-details.component';
import { AuthGuard } from './guards/auth.guard';

const routes: Routes = [
  { path: "products", component: ProductsComponent, canActivate: [AuthGuard], data: { roles: ['USER', 'ADMIN'] } },
  { path: "customers", component: CustomersComponent, canActivate: [AuthGuard], data: { roles: ['ADMIN'] } },
  { path: "orders", component: OrdersComponent, canActivate: [AuthGuard], data: { roles: ['USER', 'ADMIN'] } },
  { path: "order-details/:id", component: OrderDetailsComponent, canActivate: [AuthGuard], data: { roles: ['USER', 'ADMIN'] } }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
