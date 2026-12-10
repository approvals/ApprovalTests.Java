<a id="top"></a>

# How to verify a JDBC ResultSet

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
I run a SQL query through JDBC and want to check the rows it returns, without looping over the `ResultSet` and writing an assertion for every column.

## Solution
Pass the `ResultSet` to `SqlApprovals.verify`.
It walks every row and writes the column names and values as a CSV file.

<!-- snippet: verify_result_set -->
<a id='snippet-verify_result_set'></a>
```java
ResultSet rs = statement.executeQuery("SELECT id, name, city FROM people");
SqlApprovals.verify(rs);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyResultSetTest.java#L19-L22' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_result_set' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The approved file is created next to the test as `VerifyResultSetTest.verifyResultSet.approved.csv`:

<!-- snippet: VerifyResultSetTest.verifyResultSet.approved.csv -->
<a id='snippet-VerifyResultSetTest.verifyResultSet.approved.csv'></a>
```csv
id,name,city
"1","Ada","London"
"2","Grace","New York"
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyResultSetTest.verifyResultSet.approved.csv#L1-L4' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyResultSetTest.verifyResultSet.approved.csv' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems
1. Generated ids, timestamps and other volatile columns change between runs. Select only stable columns, or add a scrubber through `Options`. See [Scrubbers](../Scrubbers.md#top).
1. Rows without an `ORDER BY` can come back in any order. Add one so the approved file stays stable.
1. Every value is read as a string, so `null` and the text "null" look the same.

## See also
1. [How to verify a string or object](VerifyStringOrObject.md#top)
1. [Scrubbers](../Scrubbers.md#top)

---

[Back to User Guide](../README.md#top)
