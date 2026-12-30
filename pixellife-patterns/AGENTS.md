- Run `mvn test` before you report a task as done, and show the summary.
- Never change, disable or delete an existing test to make the build pass.
  If a test is wrong, say so and stop.
- Test behavior, not implementation: no tests for getters or private methods.
- Unit tests for rules, `@SpringBootTest` only for the web layer.
