<a id="top"></a>

# How to copy the approve command to the clipboard

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Example](#example)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem

My test failed and I'm happy with the new output.
I don't want to open a diff tool; I just want the shell command that approves it, ready to paste into my terminal.

## Example

Add `ClipboardReporter` to the `Options` of your verify call.
When the test fails, the move command for that test's received and approved files is on your clipboard.

<!-- snippet: clipboard_reporter -->
<a id='snippet-clipboard_reporter'></a>
```java
Options options = new Options().withReporter(new ClipboardReporter());
String command = ClipboardReporter.getAcceptApprovalText("MyTest.received.txt", "MyTest.approved.txt", false);
Approvals.verify(command, options);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/reporters/ClipboardReporterHowToTest.java#L12-L16' title='Snippet source file'>snippet source</a> | <a href='#snippet-clipboard_reporter' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

Paste the command into a terminal in the directory of your test.
For the example above, the command looks like this:

<!-- snippet: ClipboardReporterHowToTest.copyApproveCommandToClipboard.approved.txt -->
<a id='snippet-ClipboardReporterHowToTest.copyApproveCommandToClipboard.approved.txt'></a>
```txt
mv -f MyTest.received.txt MyTest.approved.txt
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/reporters/ClipboardReporterHowToTest.copyApproveCommandToClipboard.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-ClipboardReporterHowToTest.copyApproveCommandToClipboard.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

On Windows, you get a `move /Y` command instead.

## Possible problems

1. On a machine with no display, such as a CI server, nothing is copied and the reporter reports nothing.
1. The command overwrites the approved file, so check the received file first.

## See also

1. [Reporters](../reference/Reporters.md#top)
1. [Configure reporters](ConfigureReporters.md#top)
1. [`DiffReporter`](../reference/Reporters.md#top) when you want to look at the diff first.
1. [Combining reporters](../reference/Reporters.md#combining-reporters) to open a diff tool and copy the command.

---

[Back to User Guide](../README.md#top)
