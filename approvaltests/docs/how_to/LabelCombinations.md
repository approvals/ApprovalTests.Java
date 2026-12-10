<a id="top"></a>

# How to label combinations

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
I'm verifying every combination of several inputs, and the output is just rows of values.
Six months later I can't tell which column is which input, or which method produced it.
I want a header and column names in the approved file so it reads on its own.

Without labels, the approved file is just values.
`LabelCombinationsTest.withoutLabels.approved.txt`:

<!-- snippet: LabelCombinationsTest.withoutLabels.approved.txt -->
<a id='snippet-LabelCombinationsTest.withoutLabels.approved.txt'></a>
```txt
[1, small] => 2 
[1, large] => 3 
[10, small] => 20 
[10, large] => 30
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/combinations/LabelCombinationsTest.withoutLabels.approved.txt#L1-L4' title='Snippet source file'>snippet source</a> | <a href='#snippet-LabelCombinationsTest.withoutLabels.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

With labels, it says what was called and which value is which input.
`LabelCombinationsTest.labelCombinations.approved.txt`:

<!-- snippet: LabelCombinationsTest.labelCombinations.approved.txt -->
<a id='snippet-LabelCombinationsTest.labelCombinations.approved.txt'></a>
```txt
shippingCost(quantity, size)


[quantity: 1, size: small] => 2 
[quantity: 1, size: large] => 3 
[quantity: 10, size: small] => 20 
[quantity: 10, size: large] => 30
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/combinations/LabelCombinationsTest.labelCombinations.approved.txt#L1-L7' title='Snippet source file'>snippet source</a> | <a href='#snippet-LabelCombinationsTest.labelCombinations.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Solution

Create a `Labels` object with a header, input names, or both, and pass it as the first argument to `verifyAllCombinations`.

<!-- snippet: label_combinations -->
<a id='snippet-label_combinations'></a>
```java
Integer[] quantities = {1, 10};
String[] sizes = {"small", "large"};
Labels labels = new Labels().withHeader("shippingCost(quantity, size)").withLabels("quantity", "size");
CombinationApprovals.verifyAllCombinations(
    labels,
    (quantity, size) -> quantity * ("large".equals(size) ? 3 : 2),
    quantities,
    sizes);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/combinations/LabelCombinationsTest.java#L10-L19' title='Snippet source file'>snippet source</a> | <a href='#snippet-label_combinations' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems

* The labels are matched to inputs by position, so give one label per input, in the same order as the input arrays.
* Adding or changing a header or label changes the approved file, so expect to re-approve existing combination tests when you add them.

## See also

* [How to test combinations](TestCombinations.md#top)
* [CombinationApprovals reference](../reference/CombinationApprovals.md#top)

---

[Back to User Guide](../README.md#top)
