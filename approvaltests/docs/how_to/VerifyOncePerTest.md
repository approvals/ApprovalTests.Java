<a id="top"></a>

# How to verify more than once in a test

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
My test produces several different things, and I want to call verify on each of them.
ApprovalTests fails with a duplicate verify error, and I want to know why and how to allow it.

## Solution

By default, ApprovalTests allows one verify per test, because every verify would otherwise compare against the same approved file.
A second verify throws `ApprovalsDuplicateVerifyException`.

To allow more, call `allowMultipleVerifyCallsForThisMethod` in the test.
Give each extra verify its own name with `withAdditionalInformation`, so each thing gets its own approved file.

<!-- snippet: allow_multiple_verify_calls -->
<a id='snippet-allow_multiple_verify_calls'></a>
```java
Approvals.settings().allowMultipleVerifyCallsForThisMethod();
Approvals.verify("first result");
Approvals.verify("second result", new Options().forFile().withAdditionalInformation("second"));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyOncePerTestHowToTest.java#L11-L15' title='Snippet source file'>snippet source</a> | <a href='#snippet-allow_multiple_verify_calls' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

This creates two approved files.

`VerifyOncePerTestHowToTest.verifyTwiceInOneTest.approved.txt`

<!-- snippet: VerifyOncePerTestHowToTest.verifyTwiceInOneTest.approved.txt -->
<a id='snippet-VerifyOncePerTestHowToTest.verifyTwiceInOneTest.approved.txt'></a>
```txt
first result
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyOncePerTestHowToTest.verifyTwiceInOneTest.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyOncePerTestHowToTest.verifyTwiceInOneTest.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

`VerifyOncePerTestHowToTest.verifyTwiceInOneTest.second.approved.txt`

<!-- snippet: VerifyOncePerTestHowToTest.verifyTwiceInOneTest.second.approved.txt -->
<a id='snippet-VerifyOncePerTestHowToTest.verifyTwiceInOneTest.second.approved.txt'></a>
```txt
second result
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyOncePerTestHowToTest.verifyTwiceInOneTest.second.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyOncePerTestHowToTest.verifyTwiceInOneTest.second.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems

Without `withAdditionalInformation`, all verifies use the same approved file, so they must produce identical text.
That fits only when you want several ways of producing the same thing to agree.

Often the better fix is to split the test in two.
To allow it for every test in a class, use `allowMultipleVerifyCallsForThisClass`.

## See also

* [Multiple approved files in one test](MultipleApprovedFilesInOneTest.md#top)
* [Templated file names](TemplatedFileNames.md#top)
