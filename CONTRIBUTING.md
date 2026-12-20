# Contributing

Thanks for helping! This repo is community study material for the Java SE 21 Developer exam (1Z0-830).

## What makes a good contribution

- **One concept per class.** Name it after the concept (`TextBlocks`, `SealedInterfaces`), put it in the matching package under `src/main/java/ocp/`, and give it a `main` method so it can be run on its own.
- **Mark exam traps.** Use a `// TRAP:` comment for anything that compiles but behaves unexpectedly, or does not compile when you would expect it to.
- **Prove it with a test.** Add a JUnit 5 test in the mirrored package under `src/test/java/`. The exam tests what code really does, so assertions are the evidence.
- **Keep it short.** Small, focused examples beat long programs.
- **Java 21 only.** Use features that are valid for the exam version; no preview features unless the exam covers them.

## Do not submit

- Questions, answers or code copied from exam dumps, other candidates' exams, or books. Pull requests containing these will be closed.
- Content you do not have the right to share. Write examples and notes in your own words.

## Both build tools must pass

This repo intentionally supports Maven and Gradle. If you add a dependency or plugin, add it to **both** `pom.xml` and `build.gradle.kts`, then run:

```bash
./mvnw test
./gradlew test
```

## Pull requests

1. Fork the repo and create a branch (`feature/sealed-classes`).
2. Make your change and run both builds.
3. Open a pull request using the template and link any related issue.

## Reporting mistakes

Found an example or note that is wrong? Open an issue using the "Correction" template and include a minimal snippet that shows the actual behavior.

By contributing, you agree that your contribution is licensed under the MIT License.
