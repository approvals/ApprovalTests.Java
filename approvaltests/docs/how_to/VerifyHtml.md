<a id="top"></a>

# How to verify HTML

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)<!-- endToc -->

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
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyHtmlTest.java#L10-L13' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_html' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The received and approved files get the `.html` extension, so you can open them in a browser:

<!-- snippet: VerifyHtmlTest.verifyHtml.approved.html -->
<a id='snippet-VerifyHtmlTest.verifyHtml.approved.html'></a>
```html
<html><body><h1>Hello</h1><p>Welcome to ApprovalTests.</p></body></html>
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyHtmlTest.verifyHtml.approved.html#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyHtmlTest.verifyHtml.approved.html' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

---

[Back to User Guide](../README.md#top)
