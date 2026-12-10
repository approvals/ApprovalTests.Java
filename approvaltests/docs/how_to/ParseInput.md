<a id="top"></a>

# How to parse test inputs from the approved text

<!-- toc --><!-- endToc -->

## Problem
I have a table of inputs and expected results, and I don't want to write the inputs twice: once in a data structure and once in the expected text.
I'd like to write the approved text once and have my test read the inputs from it.

## Solution

Write the expected text as lines of `input -> output`.
Give it to `ParseInput.from`, say what type the input is, and pass the code under test to `verifyAll`.

<!-- snippet: parse_input -->
<a id='snippet-parse_input'></a>
```java
var expected = """
    1 -> 1
    5 -> 101
    9 -> 1001
    """;
ParseInput.from(expected).withTypes(Integer.class).verifyAll(Integer::toBinaryString);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/ParseInputHowToTest.java#L11-L18' title='Snippet source file'>snippet source</a> | <a href='#snippet-parse_input' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The text before each `->` is parsed into an `Integer` and passed to `Integer::toBinaryString`.
The result is compared with the text after the arrow.
The expected text lives in the test itself, so there is no separate `.approved` file.

To add a case, add a line.
If the output is wrong, the test fails and shows the text with the actual results.

## Variations

* `withTypes(Integer.class, Double.class)` parses comma separated inputs into several parameters, up to three.
* `withTypes(Integer[].class)` parses `1, 2, 3` into an array.
* `transformTo(...)` takes your own functions instead of types.
* `multiline()` lets a case's output span several lines.
  Only lines containing `->` start a new case.

## Possible problems

* Inputs are split on `->` and commas, so they cannot contain either.
* Blank lines are ignored.
* The expected text is part of your source, so keep the outputs short and deterministic. For large or changing output use [a file based approval](VerifyStringOrObject.md#top) and [scrubbers](../Scrubbers.md#top).

## See also

* [Test a variety of values](TestAVarietyOfValues.md#top)
* [Test combinations](TestCombinations.md#top)

---

[Back to User Guide](../README.md#top)
