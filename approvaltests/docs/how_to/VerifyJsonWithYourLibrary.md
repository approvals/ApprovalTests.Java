<a id="top"></a>

# How to Verify JSON with Your JSON Library

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Gson](#gson)
  * [Jackson 2](#jackson-2)
  * [Jackson 3](#jackson-3)
  * [XStream](#xstream)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem

My project already uses Jackson, Gson or XStream to turn objects into JSON, and I want my approved files to be produced by that same library.
I need the test output to match what my application really serializes.

## Gson

Use `JsonApprovals.verifyAsJson`.
Gson is the default library, and `JsonApprovals` lives in the core `approvaltests` artifact.

<!-- snippet: verify_json_gson -->
<a id='snippet-verify_json_gson'></a>
```java
Person person = new Person("Max", 30, "cat", "dog");
JsonApprovals.verifyAsJson(person);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonWithYourLibraryTest.java#L22-L25' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_json_gson' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

`VerifyJsonWithYourLibraryTest.gson.approved.json`

<!-- snippet: VerifyJsonWithYourLibraryTest.gson.approved.json -->
<a id='snippet-VerifyJsonWithYourLibraryTest.gson.approved.json'></a>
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
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonWithYourLibraryTest.gson.approved.json#L1-L8' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyJsonWithYourLibraryTest.gson.approved.json' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Jackson 2

Use `JsonJacksonApprovals.verifyAsJson`.
You need `jackson-databind` 2.x on your classpath.
Note that Jackson prints `"name" : "Max"` with a space before the colon, and puts short arrays on one line.

<!-- snippet: verify_json_jackson2 -->
<a id='snippet-verify_json_jackson2'></a>
```java
Person person = new Person("Max", 30, "cat", "dog");
JsonJacksonApprovals.verifyAsJson(person);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonWithYourLibraryTest.java#L31-L34' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_json_jackson2' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

`VerifyJsonWithYourLibraryTest.jackson2.approved.json`

<!-- snippet: VerifyJsonWithYourLibraryTest.jackson2.approved.json -->
<a id='snippet-VerifyJsonWithYourLibraryTest.jackson2.approved.json'></a>
```json
{
  "name" : "Max",
  "age" : 30,
  "pets" : [ "cat", "dog" ]
}
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonWithYourLibraryTest.jackson2.approved.json#L1-L5' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyJsonWithYourLibraryTest.jackson2.approved.json' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Jackson 3

Use `JsonJackson3Approvals.verifyAsJson`.
You need Jackson 3 (`tools.jackson`) on your classpath.
Jackson 3 sorts properties alphabetically by default, so `age` comes before `name`.

<!-- snippet: verify_json_jackson3 -->
<a id='snippet-verify_json_jackson3'></a>
```java
Person person = new Person("Max", 30, "cat", "dog");
JsonJackson3Approvals.verifyAsJson(person);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonWithYourLibraryTest.java#L40-L43' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_json_jackson3' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

`VerifyJsonWithYourLibraryTest.jackson3.approved.json`

<!-- snippet: VerifyJsonWithYourLibraryTest.jackson3.approved.json -->
<a id='snippet-VerifyJsonWithYourLibraryTest.jackson3.approved.json'></a>
```json
{
  "age" : 30,
  "name" : "Max",
  "pets" : [ "cat", "dog" ]
}
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonWithYourLibraryTest.jackson3.approved.json#L1-L5' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyJsonWithYourLibraryTest.jackson3.approved.json' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## XStream

Use `JsonXstreamApprovals.verifyAsJson`.
You need `xstream` on your classpath.
XStream wraps the object in a root element named after its class.

<!-- snippet: verify_json_xstream -->
<a id='snippet-verify_json_xstream'></a>
```java
Person person = new Person("Max", 30, "cat", "dog");
JsonXstreamApprovals.verifyAsJson(person);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonWithYourLibraryTest.java#L49-L52' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_json_xstream' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

`VerifyJsonWithYourLibraryTest.xstream.approved.json`

<!-- snippet: VerifyJsonWithYourLibraryTest.xstream.approved.json -->
<a id='snippet-VerifyJsonWithYourLibraryTest.xstream.approved.json'></a>
```json
{"org.approvaltests.VerifyJsonWithYourLibraryTest$Person": {
  "name": "Max",
  "age": 30,
  "pets": [
    "cat",
    "dog"
  ]
}}
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyJsonWithYourLibraryTest.xstream.approved.json#L1-L8' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyJsonWithYourLibraryTest.xstream.approved.json' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems

* Each library formats the same object differently, so switching libraries changes your approved files.
* Property order and the root wrapper depend on the library, so use the one your application really uses.
* Dates, ids and other values that change between runs need a [scrubber](../Scrubbers.md#top).
* All four also have `verifyAsJson(object, options)` overloads, and Gson, Jackson 2 and Jackson 3 accept a function that customizes the mapper or builder.

## See also

* [Verify a JSON string](VerifyJson.md#top)
* [Show nulls in verifyAsJson](ShowNullsInJson.md#top)
* [Scrubbers](../Scrubbers.md#top)

---

[Back to User Guide](../README.md#top)
