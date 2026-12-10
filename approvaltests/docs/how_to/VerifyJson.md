<a id="top"></a>

# How to verify a JSON string
<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)<!-- endToc -->

## Problem
I have a JSON string, maybe from a web service or a file, that is one long unreadable line. 
I want to approve it as nicely formatted JSON, so differences are easy to see.

## Solution

Pass the string to `JsonApprovals.verifyJson`.

<!-- snippet: verify_json -->
<a id='snippet-verify_json'></a>
```java
String json = "{\"name\":\"Max\",\"age\":30,\"pets\":[\"cat\",\"dog\"]}";
JsonApprovals.verifyJson(json);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonTest.java#L10-L13' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_json' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The JSON is pretty-printed before it is approved:

<!-- snippet: VerifyJsonTest.verifyJson.approved.json -->
<a id='snippet-VerifyJsonTest.verifyJson.approved.json'></a>
```json
{
  "name": "Max",
  "age": 30,
  "pets": [
    "cat",
    "dog"
  ]
}
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonTest.verifyJson.approved.json#L1-L8' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyJsonTest.verifyJson.approved.json' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

---

[Back to User Guide](../README.md#top)
