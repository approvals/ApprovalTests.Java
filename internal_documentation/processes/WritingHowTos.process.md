# Writing a How-To

How-tos live in `approvaltests/docs/how_to/` and `approvaltests-util/docs/how_to/`.

## Guidelines

1. **One task per page.** Title it as the goal: `# How to <do the thing>`. File name is PascalCase of the task.
2. **Start with the problem.** One or two sentences on when/why you need this. Skip it if the title says it all.
3. **Show, then explain.** Lead with a minimal working example; follow with only the notes a reader needs to adapt it.
4. **Code comes from tests.** Never hand-write Java in a how-to. Mark the code with `// begin-snippet: name` / `// end-snippet` in a test, embed it with `snippet: name`, and run `./run_markdown_templates.sh`.
5. **Show the output.** Embed the `.approved.*` file as a snippet so readers see what they will get.
6. **Steps for workflows.** If the reader must do things in order, use a numbered list. Otherwise, prose.
7. **Keep it short.** No background theory or exhaustive options; link to `reference/` or `explanations/` for that.
8. **Follow the page skeleton.** `<a id="top"></a>`, the title, `<!-- toc --><!-- endToc -->`, then `##` sections. End with a `See also` list when there are related pages.
9. **Make it findable.** Link it from the docs `README.md`, and from `reference/FeatureMap.md` and any related reference page. Link with `#top`.
