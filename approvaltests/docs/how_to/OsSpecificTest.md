<a id="top"></a>

# How to have a different approved file for each operating system

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Getting the approved file for an OS you don't have](#getting-the-approved-file-for-an-os-you-dont-have)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
My test produces slightly different output on Windows, Mac and Linux (line endings, paths, formatting).
A single `.approved` file passes on one OS and fails on the others.
I want each OS to be checked against its own approved file.

## Solution
Pass `Approvals.NAMES.asOsSpecificTest()` as the options to `verify`:

<!-- snippet: os_specific_test -->
<a id='snippet-os_specific_test'></a>
```java
String result = "Path separator: " + File.separator;
Options options = Approvals.NAMES.asOsSpecificTest();
Approvals.verify(result, options);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/namer/OsSpecificTestTest.java#L17-L21' title='Snippet source file'>snippet source</a> | <a href='#snippet-os_specific_test' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The OS name is added to the approved file name.
On a Mac, the approved file for this test is `OsSpecificTestTest.osSpecific.Mac_OS_X.approved.txt`, containing:

<!-- snippet: OsSpecificTestTest.osSpecific.Mac_OS_X.approved.txt -->
<a id='snippet-OsSpecificTestTest.osSpecific.Mac_OS_X.approved.txt'></a>
```txt
Path separator: /
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/namer/OsSpecificTestTest.osSpecific.Mac_OS_X.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-OsSpecificTestTest.osSpecific.Mac_OS_X.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

Each OS you run on gets its own `.approved` file, which you approve the first time the test runs there.

## Getting the approved file for an OS you don't have
If your CI runs on an OS you cannot run locally, use `FileCaptureReporter` to save the `.received` file from CI.
It commits and pushes the file, so you can pull it, check it, and rename it to `.approved`.
See [How to capture .received. files from CI](CaptureFilesFromCI.md#top).

## Possible problems
* The first run on a new OS fails, because that OS has no approved file yet. Approve its `.received` file and commit it.
* If the differences are only things like dates or generated ids, use a [scrubber](../Scrubbers.md#top) instead, so one approved file is enough.
* To also separate by machine, combine them with `Approvals.NAMES.asOsSpecificTest().and(Approvals.NAMES::asMachineNameSpecificTest)`.

## See also
* [Machine-name specific tests](MachineNameSpecificTest.md#top)
* [Capture .received. files from CI](CaptureFilesFromCI.md#top)
