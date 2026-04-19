# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
./gradlew build          # Compile and package
./gradlew bootRun        # Start the application (dev server)
./gradlew test           # Run all tests
./gradlew test --tests "dev.carlos.code.SomeTest"  # Run a single test class
./gradlew clean          # Clean build artifacts
```

## Architecture

Minimal Spring Boot 3 / Java 21 web application, group `dev.carlos`, artifact `code`.

- Entry point: `src/main/java/dev/carlos/code/CodeApplication.java`
- Configuration: `src/main/resources/application.properties`
- Dependencies included: `spring-boot-starter-web`, `spring-boot-starter-cache`, `spring-boot-starter-test`

The project is a blank starter — no controllers, no cache config, no templates yet. New features should follow standard Spring Boot conventions (controllers in `dev.carlos.code.controller`, services in `dev.carlos.code.service`, etc.).
