# Feature Development Process

All commits use `internal_documentation/scripts/create-commit-message.sh`.
Run it with `--help` for the risk and intention codes.

1. **Micro feature spec**
   - Write a short spec in `internal_documentation/micro_features/`, following the existing ones.
   - Commit.
   - Stop for review.

1. **Tests + code**
   - Write tests first, in `approvaltests-tests` or `approvaltests-util-tests`.
   - Follow `internal_documentation/processes/UnitTestStyleGuide.process.md`.
   - Let tests drive the design: add seams so logic is tested directly, without setting up the whole world.
   - Never approve an `.approved.*` file automatically; ask the user.
   - Run a single test with `./build_and_test -pl approvaltests-tests -am -Dsurefire.failIfNoSpecifiedTests=false -Dtest=ClassName#methodName`.
   - Implement until the full build is green (`./build_and_test`).
   - Commit at each step.

1. **User docs**
   - Add a how-to in `approvaltests/docs/how_to/` (or `approvaltests-util/docs/how_to/` for utilities), following `internal_documentation/processes/WritingHowTos.process.md`.
   - For many how-tos at once, use `internal_documentation/processes/WritingHowTosWithAgents.process.md`.
   - Code samples in docs come from tests via mdsnippets (`./run_markdown_templates.sh`), never hand-written code blocks.
   - Add a reference in `approvaltests/docs/reference/` if needed.
   - Link new docs from `approvaltests/docs/README.md` and `approvaltests/docs/reference/FeatureMap.md`.
   - Commit.

1. **Check GitHub issues**
   - Read related issues with `internal_documentation/scripts/github_issue.sh <number>`.
   - Respond and close if needed.

1. **Release**
   - Draft the release message in chat.
   - Then follow `internal_documentation/release.md`, including an upgrade guide if users need to change anything.
