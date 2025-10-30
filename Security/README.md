# Projeto: API Segura com Spring Boot e Keycloak

## Descrição do Projeto
[cite_start]Este projeto implementa uma API REST utilizando Spring Boot, com segurança baseada em tokens JWT gerenciada por um servidor de autorização Keycloak. 

## [cite_start]Passos para Configurar o Keycloak 
1.  Inicie o Keycloak na porta 8080.
2.  Crie um Realm (ex: `meurealm`).
3.  Crie um Client (ex: `meuclient`) com:
    * **Client authentication**: ON
    * **Direct access grants**: ON
4.  Crie as Realm Roles `user` e `admin`.
5.  Crie usuários e atribua as roles correspondentes.

## [cite_start]Como Rodar a Aplicação 
1.  Clone este repositório.
2.  Certifique-se de que o Keycloak está rodando na porta 8080.
3.  Execute o comando na raiz do projeto: `mvn spring-boot:run`
4.  A aplicação estará disponível em `http://localhost:8081`.

## [cite_start]Como Testar os Endpoints 
1.  [cite_start]Obtenha um token de acesso do Keycloak via Postman. [cite: 80]
2.  [cite_start]Envie o token no cabeçalho `Authorization` da requisição. [cite: 81]
    * [cite_start]Formato: `Authorization: Bearer <seu_token_jwt>` [cite: 82]

### [cite_start]Exemplos de Requisições 
* **Endpoint Público**: `GET http://localhost:8081/public`
* **Endpoint de Usuário**: `GET http://localhost:8081/user` (requer token com role `user`)
* **Endpoint de Admin**: `GET http://localhost:8081/admin` (requer token com role `admin`)