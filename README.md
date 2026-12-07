# Bricks Breaking

A colour-group puzzle game presented through a Spring Boot web application. Select bricks to clear groups, build a score, and use magic wands for isolated bricks. The project also includes user, score, comment, and rating services with JPA/JDBC and REST implementations.

## Features

- 12 × 12 Bricks Breaking board with red, yellow, and blue bricks.
- Score and remaining magic-wand status.
- Login and automatic account creation for new usernames, plus a game-over page with score, comment, and rating features.
- REST endpoints and REST clients for scores, comments, and ratings.
- PostgreSQL persistence through JPA/JDBC service implementations.

## Technology

- Java 13
- Spring Boot 2.4.4, Spring MVC, Thymeleaf
- Spring Data JPA, JDBC, PostgreSQL
- Maven

## Screenshots

![Bricks Breaking game board](Bricks_breaking/docs/screenshots/bricks-breaking.jpg)

![Login and automatic account creation form](Bricks_breaking/docs/screenshots/login-create-account.jpg)

![Completed game with score, comment, and rating](Bricks_breaking/docs/screenshots/game-over-feedback.jpg)

## Run

Requirements: Java 13, Maven, and a local PostgreSQL database named `gamestudio`.

From the `Bricks_breaking` directory, configure `GAMESTUDIO_DB_USERNAME` and `GAMESTUDIO_DB_PASSWORD` for your local PostgreSQL account, then run:

```sh
mvn spring-boot:run
```

Open `http://localhost:8080` in a browser. The app expects the database to be available at `jdbc:postgresql://localhost/gamestudio`. The schema is managed by Hibernate when the application starts.

## Project context

Academic Component Programming project. No open-source license is included in this repository.
