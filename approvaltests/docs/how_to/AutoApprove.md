<a id="top"></a>

# How to auto approve

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Auto approve](#auto-approve)
  * [Auto approve when there is no approved file](#auto-approve-when-there-is-no-approved-file)
  * [Alternative: approve everything after the run](#alternative-approve-everything-after-the-run)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
I am generating lots of approved files, or starting a new test, and I do not want to rename each .received file by hand.
I want ApprovalTests to approve the output for me, either always or only when no approved file exists yet.

## Auto approve
`AutoApproveReporter` approves every failure it reports.
The received file is copied over the approved file, so the test passes and the approved file always matches the latest output.

<!-- snippet: auto_approve -->
<a id='snippet-auto_approve'></a>
```java
String text = "Hello, World!";
Approvals.verify(text, new Options().withReporter(new AutoApproveReporter()));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/reporters/AutoApproveHowToTest.java#L12-L15' title='Snippet source file'>snippet source</a> | <a href='#snippet-auto_approve' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The first run creates this approved file:

`AutoApproveHowToTest.autoApprove.approved.txt`

<!-- snippet: AutoApproveHowToTest.autoApprove.approved.txt -->
<a id='snippet-AutoApproveHowToTest.autoApprove.approved.txt'></a>
```txt
Hello, World!
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/reporters/AutoApproveHowToTest.autoApprove.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-AutoApproveHowToTest.autoApprove.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Auto approve when there is no approved file
`AutoApproveWhenEmptyReporter` only approves when there is no approved file yet.
If an approved file exists and the output differs, it passes the failure on to another reporter, by default your normal one, so the test still fails.
Pass a reporter to its constructor to choose which one.

<!-- snippet: auto_approve_when_empty -->
<a id='snippet-auto_approve_when_empty'></a>
```java
String text = "Hello, World!";
Approvals.verify(text, new Options().withReporter(new AutoApproveWhenEmptyReporter()));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/reporters/AutoApproveHowToTest.java#L21-L24' title='Snippet source file'>snippet source</a> | <a href='#snippet-auto_approve_when_empty' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The first run creates this approved file:

`AutoApproveHowToTest.autoApproveWhenEmpty.approved.txt`

<!-- snippet: AutoApproveHowToTest.autoApproveWhenEmpty.approved.txt -->
<a id='snippet-AutoApproveHowToTest.autoApproveWhenEmpty.approved.txt'></a>
```txt
Hello, World!
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/reporters/AutoApproveHowToTest.autoApproveWhenEmpty.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-AutoApproveHowToTest.autoApproveWhenEmpty.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Alternative: approve everything after the run
Instead of changing your tests, keep your normal reporter, run the tests, and approve all the failures at once with a Python script.
Each test run logs its failures to `.approval_tests_temp/.failed_comparison.log` in your project, and downloads `approve_all.py` next to it.
Run it from your project directory:

`python3 .approval_tests_temp/approve_all.py`

It moves every `.received` file from the last run over its `.approved` file, and lists what it updated.
The same folder also has `remove_abandoned_files.py`, which deletes approved files that no test used in the last run.

The scripts come from [ApprovalTests.CommonScripts](https://github.com/approvals/ApprovalTests.CommonScripts); see [how to run them](https://github.com/approvals/ApprovalTests.CommonScripts/blob/main/docs/how_to/run.md).
To stop the download, see [How to disable automatic script downloads](DisableScriptDownloads.md#top).

## Possible problems
1. `AutoApproveReporter` hides every regression, because nothing can fail. Use it temporarily, then review the changes with `git diff` before committing.
1. Do not leave `AutoApproveReporter` in committed tests. Prefer `AutoApproveWhenEmptyReporter`, which still catches changes.
1. Output that changes between runs, such as dates or ids, will be approved as is. See [Scrubbers](../Scrubbers.md#top).

## See also
1. [How to configure reporters](ConfigureReporters.md#top)
1. [How to create a custom reporter](CreateCustomReporter.md#top)
1. [ApprovalTests.CommonScripts](https://github.com/approvals/ApprovalTests.CommonScripts)

---

[Back to User Guide](../README.md#top)
