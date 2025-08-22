# GitHub Profile Manager

API REST desenvolvida em **Kotlin + Spring Boot** para gerenciar perfis de usuário, com autenticação via **JWT** e persistência em **PostgreSQL**.


---

## 🚀 Tecnologias
- **Kotlin**
- **Spring Boot 3**
- **Spring Security (JWT)**
- **Spring Data JPA**
- **PostgreSQL**
- **Gradle Kotlin DSL**

---

## 📂 Estrutura do Projeto

```
GitHub-profile-manager/
 ├── src/
 │   ├── main/
 │   │   ├── kotlin/com/example/githubmanager
 │   │   │   ├── Application.kt
 │   │   │   ├── config/ (segurança, JWT, etc.)
 │   │   │   ├── controller/ (controllers REST)
 │   │   │   ├── dto/ (DTOs de request/response)
 │   │   │   ├── entity/ (entidades JPA)
 │   │   │   ├── repository/ (interfaces JPA)
 │   │   │   └── service/ (regras de negócio)
 │   │   └── resources/
 │   │       ├── application.properties
 │   │       └── data.sql (usuário admin inicial)
 │   └── test/ (testes automatizados)
 ├── build.gradle.kts
 ├── settings.gradle.kts
 └── README.md
```

---

##  Como Clonar
Clone o repositório diretamente do GitHub:

```bash
git clone https://github.com/Chernoobyl/GitHub-profile-manager.git
cd GitHub-profile-manager
```

---

##  Configuração

### Banco de Dados
O projeto está configurado para rodar com **PostgreSQL**.  
Altere `src/main/resources/application.properties` conforme necessário:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/githubdb
spring.datasource.username=admin
spring.datasource.password=admin
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Um usuário padrão já é criado via `data.sql`:
- **username:** `admin`  
- **password:** `admin`

---

##  Como Rodar

### 1. Subir o banco PostgreSQL local
```bash
docker run --name githubdb -e POSTGRES_USER=admin -e POSTGRES_PASSWORD=admin -e POSTGRES_DB=githubdb -p 5432:5432 -d postgres:15
```

### 2. Rodar a aplicação
```bash
./gradlew bootRun
```

A API ficará disponível em:  
👉 `http://localhost:8080`

---

##  Autenticação

### Login
`POST /auth/login`

```json
{
  "username": "admin",
  "password": "admin"
}
```

Retorna um **JWT Token** que deve ser enviado no **Authorization Header**:

```
Authorization: Bearer <token>
```

---

##  Endpoints Profiles (protegidos com JWT)

- `GET /profiles` → lista todos os perfis  
- `POST /profiles` → cria novo perfil  
- `GET /profiles/{id}` → busca por ID  
- `PUT /profiles/{id}` → atualiza perfil  
- `DELETE /profiles/{id}` → remove perfil  

Exemplo de `POST /profiles`:
```json
{
  "name": "Rafael Camargo",
  "bio": "Desenvolvedor Kotlin",
  "githubUrl": "https://github.com/Chernoobyl"
}
```

---

## Testes
Rode os testes automatizados com:
```bash
./gradlew test
```

---

