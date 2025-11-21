
# Marketplace Java Backend (POO)

Projeto de exemplo: backend 100% Java (Spring Boot) orientado a objetos para um marketplace sustentável.

## Como usar

1. Tenha Java 17+ e Maven instalados.
2. No diretório do projeto:
   ```bash
   mvn clean package
   java -jar target/marketplace-1.0.0.jar
   ```
3. O frontend (HTML/CSS) está em `src/main/resources/static` e será servido pelo Spring Boot.

## Endpoints principais (JSON)
- `GET /api/products` - listar produtos
- `GET /api/products?category=PRATOS` - filtrar por categoria
- `POST /api/auth/register` - registrar usuário
- `POST /api/auth/login` - login (token simples)
- `POST /api/cart/user/{userId}/add` - adicionar ao carrinho
- `GET /api/cart/user/{userId}` - ver carrinho
- `POST /api/orders/user/{userId}/create` - criar pedido

