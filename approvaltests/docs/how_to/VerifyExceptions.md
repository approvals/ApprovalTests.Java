<a id="top"></a>

# How to verify an exception's message

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)<!-- endToc -->

## Problem

I have code that should fail with an exception, and I want to check that it fails with the right type and message.

## Solution

Pass the failing code to `Approvals.verifyException`.

<!-- snippet: verify_exception -->
<a id='snippet-verify_exception'></a>
```java
Approvals.verifyException(() -> Integer.parseInt("not a number"));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyExceptionsTest.java#L10-L12' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_exception' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The exception's class name and message are approved:

<!-- snippet: VerifyExceptionsTest.verifyException.approved.txt -->
<a id='snippet-VerifyExceptionsTest.verifyException.approved.txt'></a>
```txt
java.lang.NumberFormatException: For input string: "not a number"
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyExceptionsTest.verifyException.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyExceptionsTest.verifyException.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

If the code does not throw, the test fails.

---

[Back to User Guide](../README.md#top)
