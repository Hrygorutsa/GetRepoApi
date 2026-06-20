# GitRepoApi

Spring Boot service that proxies GitHub's public API and returns a user's non-fork repositories with branch details.

What it returns
- Repository name
- Owner login
- For each branch: branch name and latest commit SHA

Primary endpoint
- `GET /users/{username}/repos` — retrieves the list described above. When the GitHub user is not found the service responds with HTTP 404 and a body like:

```json
{ "status": 404, "message": "User not found" }
```

Prerequisites
- Java 25
- Spring Boot 4
- Gradle z Kotlin DSL

Build and run
Build the project:

```bash
./gradlew clean build
```

Run the application locally:

```bash
./gradlew bootRun
```

Or run the produced jar (after build):

```bash
java -jar build/libs/*SNAPSHOT*.jar
```

Configuration
- The GitHub API base URL is configured via `src/main/resources/application.yaml` (property `github.api.url`). Update it for proxies or local testing.

Examples
- Fetch repositories for `Hrygorutsa`:


```bash
curl http://localhost:8080/users/Hrygorutsa/repos
```

or

GET http://localhost:8080/users/Hrygorutsa/repos

Testing
- Run unit and integration tests:

```bash
./gradlew test
```


