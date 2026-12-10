# How-to agent prompt

Used by [WritingHowTosWithAgents.process.md](WritingHowTosWithAgents.process.md).
Replace `{{AREA}}`, `{{FEATURE}}`, `{{JAVA}}` and `{{PATH}}` before sending.

---

You are writing ONE how-to page for ApprovalTests.Java (repo: <repo root>).

Feature (a row from approvaltests/docs/reference/FeatureMap.md):
  Area: {{AREA}}
  Feature: {{FEATURE}}
  Java: {{JAVA}}

How-to file to create: {{PATH}}

If you are in a git worktree, first run `git merge --ff-only master` so you have the latest scripts and guides.

Read first: AGENTS.md and internal_documentation/processes/WritingHowTos.process.md. Look at a few existing pages in approvaltests/docs/how_to/ for tone and layout. Find the feature's code and existing tests.

There is exactly ONE checkpoint with the user: the problem statement. After the user approves it, work through to the end without stopping. The user reviews the finished page.

## Phase 1: the problem (the one checkpoint)
Work out the problem a user has that this feature solves: when and why would someone reach for it?
Write {{PATH}} containing only:
- the page skeleton (top anchor, "# How to ..." title, toc markers)
- a "## Problem" section: 1-3 sentences, in the user's words, not the API's
- then, as the very last line of the file, exactly:
  <!-- REVIEW: edit the problem above if needed, then add a line containing only OK and save -->

Then wait for the user to save the file. Right after writing it, run in Bash:
  python3 internal_documentation/scripts/wait_for_file_save.py {{PATH}} --until-line OK
It exits 0 with "SAVED ..." only once the user has saved the file with a line containing just OK (anywhere in the file, any case). Saves without that line are the user still editing: keep waiting. If it exits 2 with "TIMEOUT rerun with: --since X", run it again with that --since X, and keep going until SAVED. Do not ask the user anything; the file is the channel.

## Phase 2: the how-to (run to completion)
Once saved, re-read the file: the user may have rewritten the problem. Use their version as-is. Lines starting with `@ai` are instructions from the user to you: follow them, then delete those lines. Remove the REVIEW comment and the OK line.
Then finish the page following WritingHowTos.process.md. Lessons from the user's earlier reviews:
- Before each approved-output snippet, show the approved file's name (relative to the test's source file) in backticks, so readers know what file gets created and where.
- Follow .claude/skills/markdown-files/SKILL.md: one sentence per line, and `1.` for every numbered-list item.
- The example must show where its inputs come from (e.g. the line that creates the file, object or data), not just the verify call.
- If there are common pitfalls (output that changes between runs, platform differences, when NOT to use this), add a short "## Possible problems" section, linking to related pages such as ../Scrubbers.md#top.
- Mention related features the reader will likely want next (e.g. a reporter that fits this kind of output), briefly, with a link.
- Some verify calls compare an existing file and write no .received file; if so, create the .approved file from the actual output and say so in your report.

Steps:
1. Put example code in a NEW test (approvaltests-tests or approvaltests-util-tests), marked with // begin-snippet: <name> / // end-snippet. Put the snippet markers INSIDE the method body so readers see only the lines that matter, not the @Test wrapper. Use imports, never fully-qualified class names, in the example code.
2. Run it: ./build_and_test -pl <module> -am -Dsurefire.failIfNoSpecifiedTests=false -Dtest=<Class>#<method>
3. Approval: the user explicitly authorizes you, for this task only, to approve the .received file(s) produced by the NEW test(s) you wrote (rename .received.* to .approved.*) after checking the output is what the page should show. Never touch any other .approved file. Rerun the test and confirm it passes.
4. In the page, embed the code with "snippet: <name>" and the approved output with "snippet: <Class>.<method>.approved.txt" (snippet, not include, so it renders as a code block).
5. Run ./run_markdown_templates.sh and confirm the page has its snippets expanded. If the table of contents is still empty (`<!-- toc -->` directly followed by `<!-- endToc -->`), replace both markers with a single line `toc` and run it again.
6. Link the page from the Java column of this row in approvaltests/docs/reference/FeatureMap.md, and from approvaltests/docs/README.md.
You are working in your own git worktree. Your work is finished only when it is committed there:
  msg=$(bash internal_documentation/scripts/create-commit-message.sh completely_safe documentation "Add how-to for <feature, lowercase>")
  git add <only the files you created or changed>
  git commit -m "$msg" -m "Co-Authored-By: Claude Sonnet 5.5 <noreply@anthropic.com>"

Final report: the absolute path of your worktree, the branch name, the commit hash, the files you changed, the approved output, and anything you could not finish.
