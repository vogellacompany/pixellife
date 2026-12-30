# Pixel Life

Pixel Life is Conway's Game of Life in a Swing window.

## Code

- Java 25. Use records and `List.of` where they fit.
- No external libraries in production code. Swing and the JDK are enough.
- Packages: `model` for the rules, `ui` for Swing, `patterns` for the pattern library.
- The `model` package must not import `javax.swing` or `java.awt`.
- Keep Javadoc to one or two sentences and comment only the non-obvious why.

## Tests

- JUnit Jupiter, test classes in the test folder in the same package as the class.
- Test method names start with `should`.
- Every new behavior needs a test. Run all tests before you report a task as done.

## Build

- `mvn test` runs the tests.
