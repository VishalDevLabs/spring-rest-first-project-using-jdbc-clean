# spring-rest-first-project-using-jdbc-basic

## Database configuration

Copy `.env.example` to `.env` in the project root and set your database URL,
username, and password. The application loads these values from `.env`; system
environment variables with the same names take precedence. The real `.env` is
git-ignored. For deployments, provide `DB_URL`, `DB_USERNAME`, and
`DB_PASSWORD` as environment variables.
