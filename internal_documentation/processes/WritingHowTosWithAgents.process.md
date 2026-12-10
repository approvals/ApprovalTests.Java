# Writing How-Tos with Parallel Agents

Use this to write many how-tos at once, one subagent per page, following [WritingHowTos.process.md](WritingHowTos.process.md).

## Setup

1. List the FeatureMap rows whose Java column has no link.
   Skip rows marked ✅ or ❌, and group closely related rows into one page.
1. Give each page a file name, and check it doesn't already exist.
1. Fill in [WritingHowTosWithAgents.prompt.md](WritingHowTosWithAgents.prompt.md) for each page.
1. Start one subagent per page on Sonnet, each in its own git worktree, so builds and edits don't collide.
   The prompt tells each agent to run `git merge --ff-only master` first, because worktrees can start from an older commit.

## The one checkpoint: the problem statement

1. Each agent writes only the page skeleton and a `## Problem` section, then waits with `internal_documentation/scripts/wait_for_file_save.py <file> --until-line OK`.
1. Open each problem file in VS Code as soon as it appears.
1. The user edits the problem, may add lines starting with `@ai` as instructions, and approves by adding a line containing only `OK` and saving.
   Saves without `OK` are the user still editing.
1. After that the agent works to the end without stopping.
   The prompt explicitly authorizes it to approve the `.received` output of the new tests it wrote, and nothing else.

## Bringing the work back

1. Each agent commits on its own branch and reports the commit hash.
1. Cherry-pick each commit onto `master` as it finishes.
   Conflicts are almost always in `FeatureMap.md` (keep the row that has the link) and `README.md` (keep both new lines).
1. Check each merged page:
   - its snippets are expanded
   - it has no leftover `REVIEW` comment or `OK` line
   - its table of contents is filled in
   - it still has its body: an editor holding an old copy of the file can save over the agent's work
1. Run all the new tests together on `master` and `./run_markdown_templates.sh`.
1. Open the merged pages for the user to review, apply their changes, and add any lesson that applies to every page to the prompt and to [WritingHowTos.process.md](WritingHowTos.process.md).
1. Commit and push when the user says so.
1. Remove the finished worktrees.
