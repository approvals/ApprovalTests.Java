<a id="top"></a>

# How to report nothing

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem

My test fails and I don't want any diff tool to pop up, because I'm running on a build server or just don't want windows opening.

## Solution
Pass `QuietReporter` in the `Options` of the verify call.
On failure it opens nothing.
It prints the command to approve the change to the log instead, and the test still fails.

<!-- snippet: report_nothing -->
<a id='snippet-report_nothing'></a>
```java
String result = "Hello, World!";
Options options = new Options().withReporter(QuietReporter.INSTANCE);
Approvals.verify(result, options);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/reporters/ReportNothingTest.java#L12-L16' title='Snippet source file'>snippet source</a> | <a href='#snippet-report_nothing' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The approved file is created next to the test's source file:

`ReportNothingTest.quietReporterForOneVerify.approved.txt`

<!-- snippet: ReportNothingTest.quietReporterForOneVerify.approved.txt -->
<a id='snippet-ReportNothingTest.quietReporterForOneVerify.approved.txt'></a>
```txt
Hello, World!
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/reporters/ReportNothingTest.quietReporterForOneVerify.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-ReportNothingTest.quietReporterForOneVerify.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

To silence a whole test class, annotate it with `@UseReporter(QuietReporter.class)`.

## Possible problems
1. `QuietReporter` only changes what happens on failure. The test still fails when received and approved differ.
1. With no diff tool you must look at the `.received.` file yourself. See [Reporters](../reference/Reporters.md#top).

## See also
1. [Configure reporters](ConfigureReporters.md#top)
1. [Copy the approve command to the clipboard](CopyApproveCommandToClipboard.md#top)
1. [Capture files from CI](CaptureFilesFromCI.md#top)

---

[Back to User Guide](../README.md#top)

