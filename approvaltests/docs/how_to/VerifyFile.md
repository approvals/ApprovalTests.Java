<a id="top"></a>

# How to verify a file

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Binary files](#binary-files)
  * [Possible problems](#possible-problems)<!-- endToc -->

## Problem
My code produces a file, such as a report, an export or a generated document.

## Solution

Point a `File` at the output your code generates, and pass it to `Approvals.verify`.

<!-- snippet: verify_file -->
<a id='snippet-verify_file'></a>
```java
File report = new File("target/sales-report.txt");
FileUtils.writeFile(report, "Total sales: 42\n"); // your code generates the file
Approvals.verify(report);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyFileTest.java#L14-L18' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_file' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The file's contents are compared with the approved file, and the approved file keeps the same extension:

<!-- snippet: VerifyFileTest.verifyFile.approved.txt -->
<a id='snippet-VerifyFileTest.verifyFile.approved.txt'></a>
```txt
Total sales: 42
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyFileTest.verifyFile.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyFileTest.verifyFile.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Binary files

This works particularly well for binary files, such as images, PDFs, spreadsheets or zip archives. The file is compared byte for byte, and the approved file keeps the original extension, so your diff tool or viewer can open it.

If you have the bytes in memory instead of in a file, see [How to verify binary data](VerifyBinary.md#top).

## Possible problems

`Approvals.verify(File)` compares the file exactly as it is. It does not run [scrubbers](../Scrubbers.md#top). If the file contains anything that changes from run to run, such as dates, times, GUIDs, absolute paths or machine names, the test fails every time.

- **Text files:** read the file into a string and verify that with a scrubber, using `Options.withScrubber` and `Options.forFile().withExtension` to keep the extension. See [Scrubbers](../Scrubbers.md#top).
- **Binary files:** they can't be scrubbed. Many formats embed a creation date or random IDs (PDFs and zip archives often do), so make the generator deterministic, for example by passing in a fixed date.

---

[Back to User Guide](../README.md#top)
