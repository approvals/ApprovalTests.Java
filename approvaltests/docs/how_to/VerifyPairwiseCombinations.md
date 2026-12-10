<a id="top"></a>

# How to verify pairwise combinations

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
I have a method with several parameters, each with several possible values.
Trying every combination is far too many tests, but I still want every pair of values to be exercised together at least once.

## Solution

Pass the method and one array of values per parameter to `CombinationApprovals.verifyBestCoveringPairs`.

<!-- snippet: verify_pairwise_combinations -->
<a id='snippet-verify_pairwise_combinations'></a>
```java
String[] browsers = {"Chrome", "Firefox", "Safari"};
String[] systems = {"Windows", "macOS", "Linux"};
Integer[] screenWidths = {800, 1280, 1920, 3840};
CombinationApprovals.verifyBestCoveringPairs(
    (browser, system, width) -> browser + " on " + system + " at " + width + "px",
    browsers,
    systems,
    screenWidths);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/combinations/VerifyPairwiseCombinationsTest.java#L10-L19' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_pairwise_combinations' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

Instead of all 36 combinations, only 13 are run, and every pair of values (for example, Safari with Linux, or macOS with 3840) appears together at least once:

<!-- snippet: VerifyPairwiseCombinationsTest.verifyPairwiseCombinations.approved.txt -->
<a id='snippet-VerifyPairwiseCombinationsTest.verifyPairwiseCombinations.approved.txt'></a>
```txt
Testing an optimized 13/36 scenarios:

[Chrome, Linux, 800] => Chrome on Linux at 800px 
[Chrome, Windows, 1280] => Chrome on Windows at 1280px 
[Chrome, macOS, 1920] => Chrome on macOS at 1920px 
[Chrome, Linux, 3840] => Chrome on Linux at 3840px 
[Firefox, Windows, 800] => Firefox on Windows at 800px 
[Firefox, Linux, 1280] => Firefox on Linux at 1280px 
[Firefox, Linux, 1920] => Firefox on Linux at 1920px 
[Firefox, macOS, 3840] => Firefox on macOS at 3840px 
[Safari, macOS, 800] => Safari on macOS at 800px 
[Safari, Linux, 1280] => Safari on Linux at 1280px 
[Safari, Windows, 1920] => Safari on Windows at 1920px 
[Safari, Windows, 3840] => Safari on Windows at 3840px 
[Firefox, macOS, 1280] => Firefox on macOS at 1280px
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/combinations/VerifyPairwiseCombinationsTest.verifyPairwiseCombinations.approved.txt#L1-L15' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyPairwiseCombinationsTest.verifyPairwiseCombinations.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The first line tells you how many scenarios were chosen out of the total. The saving grows quickly with more parameters.

## Possible problems

* **Not every combination is tested.** Pairwise finds problems caused by two values interacting, but a bug that needs three particular values together may be missed. If you need everything, use [verifyAllCombinations](TestCombinations.md#top).
* **The chosen combinations can change.** If you add, remove or reorder values, a different set of scenarios is picked, and the approved file changes.
* Up to 9 parameters are supported.

## See also

* [How to test combinations](TestCombinations.md#top)
* [CombinationApprovals reference](../reference/CombinationApprovals.md#top), including headers and labels for the output

---

[Back to User Guide](../README.md#top)
