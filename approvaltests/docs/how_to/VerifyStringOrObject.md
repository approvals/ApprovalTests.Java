<a id="top"></a>

# How to verify a string or object

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)<!-- endToc -->

## Problem

I have code that produces a string or an object, and I want a test that checks the whole result without writing an assertion for every piece of it.

## Solution

Pass the result to `Approvals.verify`.

<!-- snippet: verify_string -->
<a id='snippet-verify_string'></a>
```java
@Test
void verifyString()
{
  Approvals.verify("Hello, ApprovalTests!");
}
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyStringOrObjectTest.java#L7-L14' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_string' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The string is saved and compared against the approved file:

<!-- snippet: VerifyStringOrObjectTest.verifyString.approved.txt -->
<a id='snippet-VerifyStringOrObjectTest.verifyString.approved.txt'></a>
```txt
Hello, ApprovalTests!
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyStringOrObjectTest.verifyString.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyStringOrObjectTest.verifyString.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

Any other object is converted with `toString()` first:

<!-- snippet: verify_object -->
<a id='snippet-verify_object'></a>
```java
@Test
void verifyObject()
{
  Approvals.verify(java.util.Arrays.asList("apple", "banana", "cherry"));
}
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyStringOrObjectTest.java#L15-L21' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_object' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

<!-- snippet: VerifyStringOrObjectTest.verifyObject.approved.txt -->
<a id='snippet-VerifyStringOrObjectTest.verifyObject.approved.txt'></a>
```txt
[apple, banana, cherry]
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyStringOrObjectTest.verifyObject.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyStringOrObjectTest.verifyObject.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

---

[Back to User Guide](../README.md#top)
