# Contributing

flagctl is an open source project. All contributions are welcome bug fixes, new features, tests, docs.

## Pick an issue

Leave a comment on the issue you want to work on before starting, so nobody duplicates work. Issues labeled `good first issue` are scoped small and have clear instructions.

## Setup

You need Java 21 and Maven.

```bash
# Fork the repo first, then clone your fork
git clone https://github.com/YOUR_USERNAME/flagctl
cd flagctl
cp src/main/resources/application.example.properties src/main/resources/application.properties
./mvnw quarkus:dev
```

Runs with an in-memory H2 database by default, no database setup needed. The service starts on `http://localhost:8082`. Use `X-API-Key: dev-api-key` for all requests in dev mode.

If you're working on a database-related issue and need a real PostgreSQL database, fill in the datasource values in `application.properties` see the comments in `application.example.properties` for guidance.

Run the tests:

```bash
./mvnw verify
```

## Making changes

Branch off `main`:

```bash
git checkout main
git checkout -b feature/issue-7-flag-entity
```

Use `fix/` for bug fixes, `docs/` for documentation changes.

Follow [conventional commits](https://www.conventionalcommits.org/) `feat:`, `fix:`, `docs:`, `chore:`, etc.

## Opening a PR

- Open your PR against `main`
- Reference the issue it closes: `Closes #7`
- Fill in the PR template
- Wait for CI to pass before requesting a review

## Before you commit

```bash
./mvnw verify
```

Make sure the build and all tests pass. Never commit `application.properties` or any real credentials.

## Scope

Check open issues before proposing large changes. Big features need a discussion issue before a PR.