# Java 21 OCP (1Z0-830) Practice

Practice code and study notes for the **Oracle Certified Professional: Java SE 21 Developer** exam (1Z0-830). Every example is a small runnable class with a JUnit test that proves the behavior, and exam traps are marked in comments.

> **Disclaimer:** This is unofficial study material. It is not affiliated with, endorsed by, or sponsored by Oracle. Oracle, Java and OCP are trademarks of Oracle and/or its affiliates. No exam questions, exam dumps or book content are included.

- **Java:** 21
- **Build tools:** Maven and Gradle (Kotlin DSL), both supported on purpose
- **License:** MIT

## Layout

Packages follow the exam's objective areas rather than any one book's chapters, so you can use this repo with any study guide.

```
src/main/java/ocp/
├── values/          date/time, text, numeric and boolean values
├── flow/            control flow, switch, pattern matching
├── oop/             classes, records, enums, sealed types, interfaces
├── collections/     collections and generics
├── streams/         lambdas and the Streams API
├── exceptions/      exception handling
├── concurrency/     threads, executors, virtual threads
├── io/              I/O API and NIO.2
├── modules/         packaging, modules, deployment
└── localization/    locales, resource bundles, formatting
src/test/java/ocp/   JUnit 5 tests mirroring main
notes/               summaries and mistakes-log.md
```

Check the current objective list on Oracle's official 1Z0-830 exam page, since topics can change; adjust packages to match.

## Run things

| Task | Maven | Gradle |
|---|---|---|
| Run all tests | `./mvnw test` | `./gradlew test` |
| Compile only | `./mvnw compile` | `./gradlew compileJava` |
| Run one class | `./mvnw -q compile exec:java -Dexec.mainClass=ocp.values.datetime.LocalDateExamples` | `./gradlew -q runClass -PmainClass=ocp.values.datetime.LocalDateExamples` |
| Clean | `./mvnw clean` | `./gradlew clean` |

## Progress

- [ ] Values (date/time, text, numeric, boolean)
- [ ] Control flow
- [ ] Object-oriented approach
- [ ] Collections and generics
- [ ] Streams and lambdas
- [ ] Exceptions
- [ ] Concurrency
- [ ] I/O and NIO.2
- [ ] Modules and packaging
- [ ] Localization

## Book chapter map (optional, for personal reference)

If you study from a particular book, map its chapters to packages here.

| Book chapter | Package |
|---|---|
| Ch 4 | `ocp.values` |
| ... | ... |

## Contributing

Contributions are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md).
