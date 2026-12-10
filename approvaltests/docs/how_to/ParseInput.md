<a id="top"></a>

# How to parse test inputs from the approved text

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Two inputs of different types](#two-inputs-of-different-types)
  * [Variations](#variations)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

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

## Two inputs of different types

Separate the inputs with a comma, and give `withTypes` one type per input.
Here the first input is an `Integer` and the second a `String`, and `verifyAll` takes a lambda with both.

<!-- snippet: parse_input_two_types -->
<a id='snippet-parse_input_two_types'></a>
```java
var expected = """
    3, ab -> ababab
    1, hello -> hello
    2, hi -> hihi
    """;
ParseInput.from(expected).withTypes(Integer.class, String.class)
    .verifyAll((count, text) -> text.repeat(count));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/ParseInputHowToTest.java#L24-L32' title='Snippet source file'>snippet source</a> | <a href='#snippet-parse_input_two_types' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The inputs arrive in the same order as the types.

## Variations

* `withTypes` takes up to three types, for up to three inputs.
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
