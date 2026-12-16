# Spring IoC & Dependency Injection

Academic lab: interface-based dependency injection with Spring Context, XML configuration and profiles.

## What this project demonstrates

IDao and IMetier decouple the DAO and business layers. Presentation2, PresentationXML and PresentationProfiles demonstrate alternative composition approaches. Spring 6 requires JDK 17 although this POM currently targets Java 11 bytecode.

## Technology

- Java 11 compiler target; use JDK 17+ for Spring 6 and Maven
- `spring-context`
- `junit`

## Repository layout

| Path | Purpose |
| --- | --- |
| [springdi/pom.xml](springdi/pom.xml) | Build and dependency definitions |
| [springdi/src/main/java/](springdi/src/main/java/) | Application source |
| [springdi/src/main/resources/applicationContext.xml](springdi/src/main/resources/applicationContext.xml) | Runtime configuration |

## Local setup

Install a compatible JDK and Maven. Start any database or identity provider described above, then configure the connection locally. Spring Boot datasource values can be overridden with SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME and SPRING_DATASOURCE_PASSWORD.

Commands below start at the repository root:

```bash
cd springdi
mvn clean package -DskipTests
mvn compile org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=presentation.Presentation2
```

## Verification

Run `mvn test` from `springdi`. This invokes the existing Maven test lifecycle; it does not imply that an automated test suite exists. Database-backed integration tests require their configured services. For Spring Boot modules, open http://localhost:8080 after startup and exercise the routes described above.

## Configuration and security

This is an academic learning project. Demonstration accounts, permissive local settings and sample secrets are unsuitable for public deployment. Keep credentials in environment variables or untracked local configuration, and review the dependency versions before deployment. Existing generated files remain tracked until a separate cleanup is approved.

## Module documentation

The [original module guide](springdi/README.md) contains additional endpoints and configuration examples. Run its commands from the module directory shown above.
