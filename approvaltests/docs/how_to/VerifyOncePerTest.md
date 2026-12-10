<a id="top"></a>

# How to verify the same result more than once in a test

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)<!-- endToc -->

## Problem
I have two different ways of producing the same result.
I want to verify both against the same approved file, so they are both right and stay in sync.

## Solution
By default, a second verify in the same test throws `ApprovalsDuplicateVerifyException`, because it would compare against the same approved file.
Here that is exactly what you want, so allow it with `allowMultipleVerifyCallsForThisMethod`, then verify each way.

<!-- snippet: allow_multiple_verify_calls -->
<a id='snippet-allow_multiple_verify_calls'></a>
```java
Approvals.settings().allowMultipleVerifyCallsForThisMethod();
Approvals.verify(String.join(", ", names));
Approvals.verify(joinWithLoop(names));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyOncePerTestHowToTest.java#L14-L18' title='Snippet source file'>snippet source</a> | <a href='#snippet-allow_multiple_verify_calls' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

Both calls compare against one approved file.
`VerifyOncePerTestHowToTest.twoWaysToTheSameResult.approved.txt`:

<!-- snippet: VerifyOncePerTestHowToTest.twoWaysToTheSameResult.approved.txt -->
<a id='snippet-VerifyOncePerTestHowToTest.twoWaysToTheSameResult.approved.txt'></a>
```txt
Ann, Bob, Cy
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyOncePerTestHowToTest.twoWaysToTheSameResult.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyOncePerTestHowToTest.twoWaysToTheSameResult.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

If either way changes, the test fails until they agree again.

## Possible problems
* To allow it for every test in a class, use `allowMultipleVerifyCallsForThisClass`.
* If you want to verify different things in one test, each with its own approved file, see [How to have several approved files in one test](MultipleApprovedFilesInOneTest.md#top).

---

[Back to User Guide](../README.md#top)
