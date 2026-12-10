<a id="top"></a>

# How to verify a file

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)<!-- endToc -->

## Problem
My code produces a file, such as a report, an export or a generated document .

## Solution

Pass the `File` to `Approvals.verify`.

<!-- snippet: verify_file -->
<a id='snippet-verify_file'></a>
```java
Approvals.verify(report);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyFileTest.java#L16-L18' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_file' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The file's contents are compared with the approved file:

<!-- snippet: VerifyFileTest.verifyFile.approved.txt -->
<a id='snippet-VerifyFileTest.verifyFile.approved.txt'></a>
```txt
Total sales: 42
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyFileTest.verifyFile.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyFileTest.verifyFile.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

---

[Back to User Guide](../README.md#top)
