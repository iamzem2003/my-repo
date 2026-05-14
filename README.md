# Spring Boot Auth with MySQL and Redis

API demo dang ky va dang nhap bang Spring Boot. User duoc luu trong MySQL, con thong tin user tra cuu theo email duoc cache tren Redis.

Project mac dinh dung MySQL local:

- Host: `localhost`
- Port: `3306`
- Database: `test`
- Username: `root`
- Password: `duythien`

Docker Compose chi khoi dong Redis tren cong `6379`.

## Chay ung dung

```bash
docker compose up -d
mvn spring-boot:run
```

Neu muon doi thong tin MySQL ma khong sua file `application.yml`, co the dung bien moi truong:

```bash
MYSQL_URL='jdbc:mysql://localhost:3306/test?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC' \
MYSQL_USERNAME=root \
MYSQL_PASSWORD=duythien \
mvn spring-boot:run
```

## Dang ky

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"name":"Nguyen Van A","email":"a@example.com","password":"secret123"}'
```

## Dang nhap

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"a@example.com","password":"secret123"}'
```

## Kiem tra user cache

Lan dau API doc MySQL va ghi cache Redis; cac lan sau doc tu cache cho toi khi TTL het han.

```bash
curl http://localhost:8080/api/users/a@example.com
```
