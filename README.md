# Uptime Checker

A Spring Boot API that will monitor URLs and report whether they are up and how fast they respond.

**Status:** early development. The project starts, but has no endpoints yet.

## Planned
- [x] Project setup
- [ ] Register a URL to monitor
- [ ] Check URLs on a schedule
- [ ] Store status and response-time history
- [ ] Report downtime

## Run it
Requires Java 21 and Maven.

```bash
mvn spring-boot:run
```

The app starts on port 8080. Visiting it shows an error page until endpoints are added.

**In the browser:** on GitHub, choose **Code → Codespaces → Create codespace**, then run the command above.
