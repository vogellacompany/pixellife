# Pixel Life

Pixel Life is Conway's Game of Life in a Swing window.

## Code

- Java 25. Use records and `List.of` where they fit.
- No external libraries in production code, except SWT in the package `swt`.
- Packages: `model` for the rules, `ui` for Swing, `patterns` for the pattern library.
- The `model` package must not import `javax.swing` or `java.awt`.
- Keep Javadoc to one or two sentences and comment only the non-obvious why.

## Tests

- JUnit Jupiter, test classes in the test folder in the same package as the class.
- Test method names start with `should`.
- Every new behavior needs a test. Run all tests before you report a task as done.
- `mvn test` also runs the SWTBot tests in the package `swt`. They open a window for a moment.
- Every new button or field of `LifeWindow` gets an SWTBot id and a test.
- Never add `sleep` or a longer timeout to make a test pass. Explain the cause instead.

## Build

- `mvn test` runs the tests.

## Commits and pull requests

- Commit message: a subject line in imperative mood with at most 72 characters,
  then at most one short paragraph on what changed and, only if it is not obvious, why.
- No list of changed files, no test protocol and no "Generated with" footer in a commit message.
- Pull request description: two to six sentences of prose on what changed, why,
  and the advantage. No headings, no implementation plan, no test plan, no bullet list of changes.
- Never write that something was not tested.
- Never push or open a pull request unless I ask for it.
