<a id="top"></a>

# How to practice test && commit || revert (TCR)

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem

I want to practice TCR: every time my tests pass, my code is committed, and every time they fail, my changes are thrown away.
I'm using JUnit 4 and I want my test run to do this for me automatically.

## Solution

ApprovalTests has a JUnit 4 runner named `TestCommitRevertRunner`, but it is deprecated and does not commit or revert anything.
It behaves exactly like the standard JUnit 4 runner.
Use [junit-tcr-extensions](https://github.com/LarsEckart/tcr-extension) instead, which does the committing and reverting.

If you have existing tests that use the runner, they are run like this:

<!-- snippet: tcr_runner -->
<a id='snippet-tcr_runner'></a>
```java
Result result = JUnitCore.runClasses(ExampleTcrTest.class);
Approvals.verify("tests run: " + result.getRunCount() + ", failures: " + result.getFailureCount());
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/testcommitrevert/TestCommitRevertRunnerTest.java#L22-L25' title='Snippet source file'>snippet source</a> | <a href='#snippet-tcr_runner' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The approved file is `TestCommitRevertRunnerTest.testRunnerRunsTests.approved.txt`:

<!-- snippet: TestCommitRevertRunnerTest.testRunnerRunsTests.approved.txt -->
<a id='snippet-TestCommitRevertRunnerTest.testRunnerRunsTests.approved.txt'></a>
```txt
tests run: 1, failures: 0
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/testcommitrevert/TestCommitRevertRunnerTest.testRunnerRunsTests.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-TestCommitRevertRunnerTest.testRunnerRunsTests.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems

* `TestCommitRevertTest` in the feature map is an empty, deprecated marker class.
  It has no behavior to call.
* TCR is destructive: failing tests discard your work, so use it on a branch where that is acceptable.

## See also

* [junit-tcr-extensions](https://github.com/LarsEckart/tcr-extension)
