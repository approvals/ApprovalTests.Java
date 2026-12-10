<a id="top"></a>

# How to verify HTML

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [See the rendered page when a test fails](#see-the-rendered-page-when-a-test-fails)<!-- endToc -->

## Problem
My code produces an HTML page or fragment, and I want to check it with an approval test. I want the result saved as a `.html` file, so I can open it in a browser and see it rendered, not just as text.

## Solution

Pass the HTML string to `Approvals.verifyHtml`.

<!-- snippet: verify_html -->
<a id='snippet-verify_html'></a>
```java
String html = "<html><body><h1>Hello</h1><p>Welcome to ApprovalTests.</p></body></html>";
Approvals.verifyHtml(html);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyHtmlTest.java#L14-L17' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_html' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The received and approved files get the `.html` extension, so you can open them in a browser:

<!-- snippet: VerifyHtmlTest.verifyHtml.approved.html -->
<a id='snippet-VerifyHtmlTest.verifyHtml.approved.html'></a>
```html
<html><body><h1>Hello</h1><p>Welcome to ApprovalTests.</p></body></html>
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyHtmlTest.verifyHtml.approved.html#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyHtmlTest.verifyHtml.approved.html' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## See the rendered page when a test fails

A diff tool shows you what changed in the HTML text. To also see the page rendered, combine reporters with a `MultiReporter`: `DiffReporter` opens your diff tool, and `ReportByOpeningFiles` opens the received and approved `.html` files in your system browser.

<!-- snippet: verify_html_open_in_browser -->
<a id='snippet-verify_html_open_in_browser'></a>
```java
MultiReporter diffAndBrowser = new MultiReporter(new DiffReporter(), new ReportByOpeningFiles());
Approvals.verifyHtml(html, new Options(diffAndBrowser));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyHtmlTest.java#L24-L27' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_html_open_in_browser' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

See also: [Reporters](../reference/Reporters.md#top)

---

[Back to User Guide](../README.md#top)
