<a id="top"></a>

# How to verify console output

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Standard error and both streams](#standard-error-and-both-streams)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
My code prints to the console with `System.out` or `System.err`, and I want to test what it prints without changing it to return a string.

## Solution
Wrap the code in a `ConsoleOutput` inside a try-with-resources block.
It captures everything written to `System.out` and `System.err`, and puts the real streams back when the block ends.
Then call `verifyOutput()`.

<!-- snippet: verify_console_output -->
<a id='snippet-verify_console_output'></a>
```java
try (ConsoleOutput console = new ConsoleOutput())
{
  System.out.println("Hello, World!"); // your code prints
  console.verifyOutput();
}
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyConsoleOutputTest.java#L11-L17' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_console_output' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The captured text is verified like any other string:

<!-- snippet: VerifyConsoleOutputTest.verifyConsoleOutput.approved.txt -->
<a id='snippet-VerifyConsoleOutputTest.verifyConsoleOutput.approved.txt'></a>
```txt
Hello, World!
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyConsoleOutputTest.verifyConsoleOutput.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyConsoleOutputTest.verifyConsoleOutput.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Standard error and both streams
1. `console.verifyError()` verifies what was written to `System.err`.
1. `console.verifyAll()` verifies both, under `Output:` and `Error:` headings.
1. `console.getOutput()` and `console.getError()` return the text if you want to verify it yourself.

Each verify method also accepts `Options`, for example to add a [scrubber](../Scrubbers.md#top).

## Possible problems
1. Output containing dates, times, ids or timings changes between runs. Use a scrubber through `Options`. See [Scrubbers](../Scrubbers.md#top).
1. `ConsoleOutput` replaces `System.out` and `System.err` for the whole JVM. Always use try-with-resources, and avoid it in tests that run in parallel.
1. Output from a logging framework that holds its own reference to the original stream is not captured.

## See also
1. [How to verify a string or object](VerifyStringOrObject.md#top)
1. [Scrubbers](../Scrubbers.md#top)

---

[Back to User Guide](../README.md#top)
