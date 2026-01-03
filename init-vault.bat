@echo off
echo Initializing Vault Secrets...

REM Wait for Vault to be ready (rudimentary check)
timeout /t 10

REM Global Secrets (application)
curl -H "X-Vault-Token: root" -X POST -d "{\"spring.datasource.password\":\"root\", \"spring.ai.google.genai.api-key\":\"INSERT_YOUR_API_KEY_HERE\"}" http://localhost:8200/v1/secret/application

REM Billing Service
curl -H "X-Vault-Token: root" -X POST -d "{\"spring.security.oauth2.client.registration.keycloak.client-secret\":\"billing-secret\"}" http://localhost:8200/v1/secret/billing-service

REM Customer Service
curl -H "X-Vault-Token: root" -X POST -d "{\"spring.security.oauth2.client.registration.keycloak.client-secret\":\"customer-secret\"}" http://localhost:8200/v1/secret/customer-service

REM Inventory Service
curl -H "X-Vault-Token: root" -X POST -d "{\"spring.security.oauth2.client.registration.keycloak.client-secret\":\"inventory-secret\"}" http://localhost:8200/v1/secret/inventory-service

REM Order Service
curl -H "X-Vault-Token: root" -X POST -d "{\"spring.security.oauth2.client.registration.keycloak.client-secret\":\"order-secret\"}" http://localhost:8200/v1/secret/order-service

echo Vault secrets initialized.
echo PLEASE UPDATE THE API KEY IN VAULT:
echo curl -H "X-Vault-Token: root" -X POST -d "{\"spring.datasource.password\":\"root\", \"spring.ai.google.genai.api-key\":\"YOUR_REAL_KEY\"}" http://localhost:8200/v1/secret/application
pause
