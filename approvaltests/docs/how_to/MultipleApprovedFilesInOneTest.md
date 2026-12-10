<a id="top"></a>

# How to have several approved files in one test

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Files of different types](#files-of-different-types)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
My test checks more than one thing, and I want each one saved in its own approved file instead of cramming them all into one.
If one part changes, I want to see and approve just that file.

## Solution

Create a file counter with `Approvals.NAMES.useMultipleFiles()`.
Pass `files.next()` as the options to each `verify` call.

<!-- snippet: multiple_approved_files -->
<a id='snippet-multiple_approved_files'></a>
```java
FileCounter files = Approvals.NAMES.useMultipleFiles();
Approvals.verify("Dear Ann, your order has shipped.", files.next());
Approvals.verify("Subject: Order shipped", files.next());
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/namer/MultipleApprovedFilesTest.java#L11-L15' title='Snippet source file'>snippet source</a> | <a href='#snippet-multiple_approved_files' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

Each call gets its own numbered approved file, next to `MultipleApprovedFilesTest.java`:

`MultipleApprovedFilesTest.severalFilesInOneTest.1.approved.txt`:

<!-- snippet: MultipleApprovedFilesTest.severalFilesInOneTest.1.approved.txt -->
<a id='snippet-MultipleApprovedFilesTest.severalFilesInOneTest.1.approved.txt'></a>
```txt
Dear Ann, your order has shipped.
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/namer/MultipleApprovedFilesTest.severalFilesInOneTest.1.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-MultipleApprovedFilesTest.severalFilesInOneTest.1.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

`MultipleApprovedFilesTest.severalFilesInOneTest.2.approved.txt`:

<!-- snippet: MultipleApprovedFilesTest.severalFilesInOneTest.2.approved.txt -->
<a id='snippet-MultipleApprovedFilesTest.severalFilesInOneTest.2.approved.txt'></a>
```txt
Subject: Order shipped
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/namer/MultipleApprovedFilesTest.severalFilesInOneTest.2.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-MultipleApprovedFilesTest.severalFilesInOneTest.2.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Files of different types

When the outputs are different kinds of file, set the extension on each call.
Each file then keeps its own extension, so your diff tool opens it properly.

<!-- snippet: multiple_approved_file_types -->
<a id='snippet-multiple_approved_file_types'></a>
```java
FileCounter files = Approvals.NAMES.useMultipleFiles();
Approvals.verify("<p>Your order has shipped.</p>", files.next().forFile().withExtension(".html"));
Approvals.verify("order,status\n1001,shipped", files.next().forFile().withExtension(".csv"));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/namer/MultipleApprovedFilesTest.java#L21-L25' title='Snippet source file'>snippet source</a> | <a href='#snippet-multiple_approved_file_types' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

This creates these files, next to `MultipleApprovedFilesTest.java`:

`MultipleApprovedFilesTest.severalFileTypesInOneTest.1.approved.html`:

<!-- snippet: MultipleApprovedFilesTest.severalFileTypesInOneTest.1.approved.html -->
<a id='snippet-MultipleApprovedFilesTest.severalFileTypesInOneTest.1.approved.html'></a>
```html
<p>Your order has shipped.</p>
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/namer/MultipleApprovedFilesTest.severalFileTypesInOneTest.1.approved.html#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-MultipleApprovedFilesTest.severalFileTypesInOneTest.1.approved.html' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

`MultipleApprovedFilesTest.severalFileTypesInOneTest.2.approved.csv`:

<!-- snippet: MultipleApprovedFilesTest.severalFileTypesInOneTest.2.approved.csv -->
<a id='snippet-MultipleApprovedFilesTest.severalFileTypesInOneTest.2.approved.csv'></a>
```csv
order,status
1001,shipped
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/namer/MultipleApprovedFilesTest.severalFileTypesInOneTest.2.approved.csv#L1-L2' title='Snippet source file'>snippet source</a> | <a href='#snippet-MultipleApprovedFilesTest.severalFileTypesInOneTest.2.approved.csv' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems

* The numbers follow call order, so adding or reordering a `verify` call changes which file each one compares against.
  Add new calls at the end.
* If you only need to tell parameterized runs apart, use `Approvals.NAMES.withParameters(...)` instead.
* If the output varies between runs, see [Scrubbers](../Scrubbers.md#top).
* The test stops at the first failing `verify`, so later files are only compared once earlier ones pass.

## See also

* [Verify multiple files](VerifyMultipleFiles.md#top)
* [Parameterized tests](ParameterizedTest.md#top)

---

[Back to User Guide](../README.md#top)
