# ApprovalTests.Java Agent Instructions

## Build & Test
- **Full build:** `./build_and_test` (takes 1-2 min; auto-formats code via Maven formatter plugin)
- **Single test:** `./build_and_test -pl approvaltests-tests -am -Dsurefire.failIfNoSpecifiedTests=false -Dtest=ClassName#methodName` (`-am` builds the modules it depends on; without it the test module may not compile)
- Tests run with `en_US` locale (surefire config). Java target is 1.8.

## Architecture
See **ARCHITECTURE.md** for the full codemap (module structure, key types, and the verify flow). In short: Writers generate output → Namers determine file paths → Approvers compare received vs. approved → Reporters show diffs on failure. Entry point: `Approvals.verify()`.

## Processes
Step-by-step processes (feature development, fixing issues, writing how-tos, upgrading dependencies) live in `internal_documentation/processes/`.

## Key Rules
- **NEVER** approve a test (update `.approved.*` files) automatically — always prompt the user. Commit `.approved.*` files; never commit `.received.*` files.
- Make file changes directly without asking permission (repo is under git, user can revert).
- The build auto-formats code — do not worry about formatting.

## Code Style
- Allman brace style (opening brace on new line). camelCase methods, PascalCase classes.
- Uses custom `org.lambda` utilities over Java Streams in core code.
- Heavy use of `public static` overloaded methods for the main API.
- Do not add unnecessary comments. Follow existing patterns in neighboring files.

## Commit messages
Use `internal_documentation/scripts/create-commit-message.sh` to build every commit message in this repo. Run `bash internal_documentation/scripts/create-commit-message.sh <risk> <intention> "<message>"` and use its stdout as the commit message.
Run it with `--help` to see the risk and intention codes and what they mean.
