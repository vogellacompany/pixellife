---
name: commit
description: Commit the current changes with a short message that follows the project rules. Use it when the user asks to commit, for example "commit this".
---

1. Run `git status` and `git diff` and read the changes.
2. Run the tests with the command from AGENTS.md. If a test fails, do not commit, report the failure instead.
3. Stage only the files of this change, never `git add -A` or `git add .`.
4. Write the message as AGENTS.md describes for commit messages.
5. Commit with `git commit --trailer "Assisted-by: AI agent"` and show the message.
6. Do not push.
