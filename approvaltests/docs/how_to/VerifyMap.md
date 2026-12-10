<a id="top"></a>

# How to verify a map

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)<!-- endToc -->

## Problem
I have a Map of keys and values, like settings or a lookup table, and I want to check that all of it is what I expect.
I want the output to be easy to read & easy to diff. I also want it to be consistent from run to run.
ok

## Solution

Pass the map to `Approvals.verify`.

<!-- snippet: verify_map -->
<a id='snippet-verify_map'></a>
```java
Map<String, Integer> stock = new TreeMap<>();
stock.put("apples", 12);
stock.put("bananas", 0);
stock.put("cherries", 250);
Approvals.verify(stock);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyMapTest.java#L13-L19' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_map' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

Each entry is written on its own line as `key : value`:

<!-- snippet: VerifyMapTest.verifyMap.approved.txt -->
<a id='snippet-VerifyMapTest.verifyMap.approved.txt'></a>
```txt
apples : 12 
bananas : 0 
cherries : 250
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyMapTest.verifyMap.approved.txt#L1-L3' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyMapTest.verifyMap.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

A `TreeMap` keeps the entries sorted, so the output is stable from run to run.

---

[Back to User Guide](../README.md#top)
