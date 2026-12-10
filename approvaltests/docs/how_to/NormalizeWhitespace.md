<a id="top"></a>

# How to normalize whitespace
<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
My test output has a time like "3:30 PM", and it passes on one machine but fails on another, even though the text looks identical.
The two files differ only in an invisible space character that changes with the Java version.

## Solution
Pass a `NormalizeSpacesScrubber` in the options.
It replaces the narrow no-break space (`\u202F`) with a normal space before comparing.

<!-- snippet: normalize_spaces -->
<a id='snippet-normalize_spaces'></a>
```java
String time = "Meeting at 3:30\u202FPM";
Approvals.verify(time, new Options(new NormalizeSpacesScrubber()));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/scrubbers/NormalizeWhitespaceTest.java#L12-L15' title='Snippet source file'>snippet source</a> | <a href='#snippet-normalize_spaces' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The approved file contains a plain space:

<!-- snippet: NormalizeWhitespaceTest.normalizeSpaces.approved.txt -->
<a id='snippet-NormalizeWhitespaceTest.normalizeSpaces.approved.txt'></a>
```txt
Meeting at 3:30 PM
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/scrubbers/NormalizeWhitespaceTest.normalizeSpaces.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-NormalizeWhitespaceTest.normalizeSpaces.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems
Newer Java versions format times such as `3:30 PM` with a narrow no-break space, which is why older and newer JVMs disagree.
This scrubber only handles that one character; other whitespace is left alone.
To change other text, use a [RegExScrubber](../Scrubbers.md#regex-scrubbing).
To combine scrubbers, see [scrubbing multiple parts](../Scrubbers.md#scrubbing-multiple-parts-of-a-string).

## See also
* [Scrubbers](../Scrubbers.md#top)
* [Consistent Time Zones](ConsistentTimeZones.md#top)

---

[Back to User Guide](../README.md#top)
