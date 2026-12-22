# Password reset API guide

This project now has three public authentication endpoints. All request/response DTOs are in `com.velocity.insurance.dto`.

## 1. Register a user

`POST http://localhost:8080/api/auth/register`

```json
{
  "name": "Test User",
  "email": "test@gmail.com",
  "password": "OldPass@123"
}
```

Expected: HTTP 201 with `status`, `message`, and `userId`. The password is stored using BCrypt.

## 2. Generate a password-reset token

`POST http://localhost:8080/api/auth/forgot-password`

```json
{
  "email": "test@gmail.com"
}
```

Expected: HTTP 200 with `status`, `message`, and a generated token. The token expires after 15 minutes. For this development project, the raw token is returned so it can be copied into Postman. In production, deliver it to the registered user's email instead.

The raw token is not stored in the database. Its SHA-256 hash is stored in the existing `token` and `token_hash` columns for compatibility with the table shown in the supplied screenshot. The `user_id` relationship is one-to-one, so requesting a new token replaces the user's previous token.

## 3. Reset the password

`POST http://localhost:8080/api/auth/reset-password`

```json
{
  "token": "PASTE_THE_TOKEN_FROM_STEP_2",
  "newPassword": "NewPass@123"
}
```

Expected: HTTP 200:

```json
{
  "status": "SUCCESS",
  "message": "Password reset successful"
}
```

The service hashes the submitted token and compares it with the stored hash, checks expiry and one-time use, updates the user's BCrypt password, and marks the token as used.

## Database checks

```sql
SELECT id, name, email, password FROM users;
SELECT id, expiry_date, token_hash, used, user_id, token FROM password_reset_tokens;
```

Both `token` and `token_hash` contain the SHA-256 hash; neither contains the raw token.

## Notes

- Ensure MySQL is running and the database configured in `src/main/resources/application.properties` exists.
- The project uses `spring.jpa.hibernate.ddl-auto=update`; back up existing data before changing entity mappings.
- `spring-boot-starter-validation` is used for request validation.
- The project build could not be run in this environment because the Maven wrapper could not download Maven from Maven Central. Import the project as an existing Maven project in STS/Eclipse, then run **Maven > Update Project** and **Run As > Maven test**.
- Before production use, add email delivery, rate limiting, generic forgot-password responses to avoid account enumeration, HTTPS, and secure operational logging. Do not log reset tokens.
