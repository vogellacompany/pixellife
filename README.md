# Pixel Life

Pixel Life is Conway's Game of Life in Java, the sample application of the vogella training and book "Java Development with Eclipse and AI".
The course is on [learn.vogella.com](https://learn.vogella.com/courses/details/eclipse-ide).

This repository contains the state of the code before each exercise, so you can start with any exercise or compare your result with a tested solution.
Your own code, or the code of your agent, may look different as long as the tests are green.

## Projects

| Folder | Content |
|---|---|
| `com.vogella.pixellife` | Pixel Life itself, a plain Java project first and a Maven project from the tag `before-git` on |
| `pixellife-patterns` | A Spring Boot service for patterns, from the tag `before-springboot-tests` on |
| `gittraining-sample` | A calculator with a Swing user interface, from the tag `before-migrate-springboot` on |

## Tags

Each tag is the state before an exercise.
Two tags can point to the same commit, if the exercise between them does not change the project.

| Tag | Exercise which starts here |
|---|---|
| `before-codegen` | Content assist, quick fix and code generation |
| `before-refactoring` | Refactor the Board class |
| `before-templates` | Code templates for Swing buttons and tests |
| `before-ui` | Bring Pixel Life to the screen with Swing |
| `before-debugging` | Hunt the edge bug with the debugger |
| `before-junit` | Protect Pixel Life with JUnit tests |
| `before-maven` | Build Pixel Life with Maven |
| `before-git` | Put Pixel Life under Git |
| `before-mylyn` | Work on Pixel Life task by task |
| `before-ai` | The first exercises with an agent, and: Let an agent add a pattern library |
| `before-tests` | Let AI write tests and review them |
| `before-rules` | Give the agent project rules and add color by age |
| `before-skills` | Share rules and skills between agents |
| `before-review` | Review the changes of an AI agent |
| `before-buildgit` | Use AI for commit messages, merge conflicts and dependencies |
| `before-copilot` | Use GitHub Copilot on Pixel Life |
| `before-antigravity` | Use Antigravity on Pixel Life |
| `before-mcp` | The exercises with the Eclipse MCP server and Claude Code |
| `before-opencode-mcp` | Let opencode with a local model fix a failing test through the Eclipse MCP server |
| `before-ai-debugging` | Debug with AI |
| `before-rle` | Capstone: Import patterns from RLE files with an agent |
| `before-springboot-tests` | Let an agent test a Spring Boot service against a specification |
| `before-springboot-test-first` | Write the tests first and let an agent implement the feature |
| `before-swtbot` | Build an SWT window with an agent |
| `before-swtbot-tests` | Protect the SWT window with SWTBot tests |
| `before-migrate-springboot` | Migrate the Calculator to Spring Boot with an agent |
| `before-migrate-swt` | Migrate the Calculator user interface from Swing to SWT with an agent |

The branch `main` contains the result of the last Pixel Life exercise and the calculator with its tests.
The two migrations are alternatives, their results are on the branches `solution-spring-boot` and `solution-swt`.

## Check out a tag

If you check out a tag directly, Git is on no branch (detached HEAD) and your commits are easy to lose.
Create your own branch from the tag instead.

```bash
git clone https://github.com/vogellacompany/pixellife.git
cd pixellife
git switch -c my-work before-rules
```

In this repository, `main` already contains the solutions.
So wherever an exercise says `main` or "main branch", use your branch `my-work`, for example `git switch my-work` instead of `git switch main`.

* The exercises from `before-rules` to `before-buildgit` commit on the main branch: commit on `my-work`.
  If an exercise creates a branch, for example `toad`, create it from `my-work` and merge it back into `my-work`.
* The exercise of `before-tests` expects the branch `pattern-library` of the exercise before it.
  Create it with `git switch -c pattern-library` after the commands above, and merge it into `my-work` at the end.

To start again with another exercise, commit your work and create another branch from its tag.

## Import into Eclipse

You need Java 25 and Eclipse 2026-06 or newer.

* Up to the tag `before-maven`: select _File > Import... > General > Existing Projects into Workspace_ and choose the folder of the clone.
* From the tag `before-git` on: select _File > Import... > Maven > Existing Maven Projects_ and choose the folder of the project, for example `com.vogella.pixellife`.

If you change the tag later, remove the project from the workspace without deleting its files and import it again, or press `F5` and `Alt+F5` on it.

Start agents in the folder of the project, not in the root folder of the repository, because the instruction file and the skills are there.

## Build

From the tag `before-git` on, run the following command in the folder of a project.

```bash
mvn verify
```

From the tag `before-swtbot-tests` on, the build of Pixel Life opens an SWT window for a moment, so it needs a screen.

## Bugs on purpose

* From `before-codegen` to `before-debugging`, `Board.wrap()` contains a bug at the edge of the board.
  You find it in the debugging exercise, and it is fixed from `before-junit` on.
* In `before-springboot-tests`, `PatternService` accepts rows of different lengths.
  All tests are green, because the test for this rule is part of the exercise.
  It is fixed from `before-springboot-test-first` on.

The exercises which plant a bug themselves start and end with a correct project, so no tag contains these bugs.

## Differences to the exercises

* Git does not store empty packages, so create the package `com.vogella.pixellife.ui` yourself if you start with `before-codegen` to `before-ui`.
* `before-springboot-tests` already contains the generated Spring Boot project with the three classes of the exercise, so you can skip its creation and `git init`.
* The `pom.xml` selects the SWT library of your platform with Maven profiles, so that the project builds on Windows, Linux and macOS.
* From `before-git` on, your clone is already a Git repository.
  To do the first part of the Git exercise, copy the folder `com.vogella.pixellife` out of the clone and import the copy.
* The Maven Wrapper of the exercise about it is not part of the tags.
  If you want to use `./mvnw` in a later exercise, create it with `mvn wrapper:wrapper`.
* `.claude/skills` is a symbolic link.
  On Windows, Git creates it only if the developer mode is on and `core.symlinks` is `true`.

## License

Eclipse Public License 2.0, see [LICENSE](LICENSE).
The calculator in `gittraining-sample` is a copy of [vogellacompany/gittraining-sample](https://github.com/vogellacompany/gittraining-sample), its files keep their copyright notices and the Eclipse Public License 1.0.
SWTBot in `com.vogella.pixellife/lib` is an unchanged library of the [Eclipse SWTBot project](https://eclipse.dev/swtbot/) under the Eclipse Public License.
