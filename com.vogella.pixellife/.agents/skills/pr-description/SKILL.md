---
name: pr-description
description: Write the description of a pull request for the current branch. Use it when the user asks for a pull request text or description.
---

1. Find the target branch of the pull request: the one the user names, otherwise the main branch of the project.
   Ask if you are not sure.
2. Read the commits with `git log <target>..HEAD` and the changes with `git diff <target>...HEAD`.
3. Write the description as AGENTS.md describes for pull requests.
4. Show the text. Do not push and do not create the pull request.
