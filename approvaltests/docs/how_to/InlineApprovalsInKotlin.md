<a id="top"></a>

# How to use inline approvals in Kotlin

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Pro tip: start with an empty string](#pro-tip-start-with-an-empty-string)
  * [What happens on failure](#what-happens-on-failure)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
My tests are written in Kotlin, and I want the expected result to sit inside the test, as a Kotlin string, instead of in a separate approved file.
When the result changes I want the diff to show my Kotlin source updated, not Java.

## Solution

Pass `Options().inline(expected)` to `verify`, where `expected` is a Kotlin raw string.
There is nothing else to configure: ApprovalTests sees that the test's source file is a `.kt` file and uses `InlineKotlinReporter` for you.

<!-- snippet: inline_kotlin -->
<a id='snippet-inline_kotlin'></a>
```kt
val squares = (1..3).map { "$it squared is ${it * it}" }
val expected = """
    1 squared is 1
    2 squared is 4
    3 squared is 9
    """.trimIndent()
Approvals.verify(squares.joinToString("\n"), Options().inline(expected))
```
<sup><a href='/approvaltests-tests/src/test/kotlin/org/approvaltests/inline/KotlinInlineHowToTest.kt#L11-L19' title='Snippet source file'>snippet source</a> | <a href='#snippet-inline_kotlin' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

No `.approved.` file is created, because the expected text is the `expected` string in the test.

## Pro tip: start with an empty string

You don't need to write the expected text yourself.
Start with `Options().inline("")` and run the test.
It fails, and the diff tool shows your test method with a new `val expected = """..."""` at the top, holding the actual output.
Accept that change, then pass the new variable in by changing `inline("")` to `inline(expected)`.

## What happens on failure

When the result differs, the reporter writes a copy of your Kotlin file with `val expected = """..."""` replaced by the actual output, and opens it in your diff tool next to the real source.
Move the new text over to accept the change, or leave the source alone to reject it.
If the test has no `expected` yet, one is added at the top of the method.

## Possible problems

* The test class must live in a `.kt` file named after the class, such as `KotlinInlineHowToTest.kt`.
* The expected value must be declared as `val expected = """..."""`, so the reporter can find and replace it.
* Output that changes between runs will keep failing; see [Scrubbers](../Scrubbers.md#top).

## See also

* [How to use inline approvals](InlineApprovals.md#top)
* [Inline Approvals Workflow](../explanations/InlineApprovalsWorkflow.md#top)
