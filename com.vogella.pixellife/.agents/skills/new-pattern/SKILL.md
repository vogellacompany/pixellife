---
name: new-pattern
description: Add a Game of Life pattern to PatternLibrary. Use it when the user asks for a new pattern, for example "add the pulsar".
---

1. Look up the cells of the pattern and show them as text rows, `O` for a living and `.` for a dead cell.
   Ask if you are not sure about the cells.
2. Add a constant to `PatternLibrary` in the style of the existing ones, and add it to `all()`.
3. Add a test to `PatternTest`: an oscillator is back in its start state after one full period, a still life does not change.
4. Run the tests with the command from AGENTS.md and report the result.
