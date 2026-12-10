# Writing a How-To

How-tos live in `approvaltests/docs/how_to/` and `approvaltests-util/docs/how_to/`.
Follow `.claude/skills/markdown-files/SKILL.md`: one sentence per line, and `1.` for every numbered item.

## Guidelines

1. **One task per page.**
   Title it as the goal: `# How to <do the thing>`.
   File name is PascalCase of the task.
1. **Start with the problem.**
   One to three sentences, in the user's words, not the API's.
   When the feature changes what the output looks like, show the output without it and then with it, right in the problem section.
1. **Show, then explain.**
   Lead with a minimal working example; follow with only the notes a reader needs to adapt it.
1. **Show where the inputs come from.**
   The example includes the line that creates the file, object or data, not just the `verify` call.
1. **Code comes from tests.**
   Never hand-write Java in a how-to.
   Mark the code with `// begin-snippet: name` / `// end-snippet` inside the test method body, use imports rather than fully qualified names, embed it with `snippet: name`, and run `./run_markdown_templates.sh`.
   Short prose tips with inline code are fine when the steps can't be shown by a passing test.
1. **Show the output.**
   Embed the `.approved.*` file with `snippet:` (not `include:`) so it renders as a code block.
   Put the approved file's name, relative to the test, in backticks just before it, so readers know what gets created and where.
1. **Steps for workflows.**
   If the reader must do things in order, use a numbered list.
   Otherwise, prose.
1. **Cover the pitfalls.**
   Add a short `## Possible problems` section when there are common traps: output that changes between runs (link [Scrubbers](../../approvaltests/docs/Scrubbers.md)), platform differences, or when to use a different feature instead.
   Mention alternatives and related features the reader will likely want next, with a link.
1. **Keep it short.**
   No background theory or exhaustive options; link to `reference/` or `explanations/` for that.
1. **Follow the page skeleton.**
   `<a id="top"></a>`, the title, a line containing only `toc`, then `##` sections.
   mdsnippets turns `toc` into the table of contents; if a page ever shows `<!-- toc --><!-- endToc -->` with nothing between, replace both markers with `toc` and rerun it.
   End with a `See also` list when there are related pages.
1. **One page can cover several related features.**
   Give each feature its own `##` section and link each FeatureMap row to its section anchor.
1. **Make it findable.**
   Link it from the docs `README.md`, and from `reference/FeatureMap.md` and any related reference page.
   Link with `#top`.
1. **Check the feature is real before documenting it.**
   If it is deprecated or does nothing, stop and ask whether to document, point elsewhere, or remove it.
