<a id="top"></a>

# How to verify a Velocity template

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Change the file type](#change-the-file-type)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
My code fills in a Velocity template to produce a report or a page, and I want to check the result with an approval test.
I want it to be simple to manage coordinating the templates and test results.

## Solution
Put the data in the Velocity context with `VelocityApprovals.verify`.

<!-- snippet: verify_velocity_template -->
<a id='snippet-verify_velocity_template'></a>
```java
List<String> items = Arrays.asList("apples", "bread", "cheese");
VelocityApprovals.verify(context -> context.put("items", items));
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/velocity/VerifyVelocityTemplateTest.java#L13-L16' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_velocity_template' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The template lives next to the test and is named after it, like the approved file.
`VerifyVelocityTemplateTest.verifyTemplate.template.txt`:

<!-- snippet: VerifyVelocityTemplateTest.verifyTemplate.template.txt -->
<a id='snippet-VerifyVelocityTemplateTest.verifyTemplate.template.txt'></a>
```txt
Shopping list:
#foreach($item in $items)
* $item
#end
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/velocity/VerifyVelocityTemplateTest.verifyTemplate.template.txt#L1-L4' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyVelocityTemplateTest.verifyTemplate.template.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The filled-in template is verified.
`VerifyVelocityTemplateTest.verifyTemplate.approved.txt`:

<!-- snippet: VerifyVelocityTemplateTest.verifyTemplate.approved.txt -->
<a id='snippet-VerifyVelocityTemplateTest.verifyTemplate.approved.txt'></a>
```txt
Shopping list:
* apples
* bread
* cheese
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/velocity/VerifyVelocityTemplateTest.verifyTemplate.approved.txt#L1-L4' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyVelocityTemplateTest.verifyTemplate.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

So each test has its template, its approved result, and the code that fills it in, side by side.

## Change the file type
The template and approved file use the extension from the options.
To render HTML, pass `new Options().forFile().withExtension(".html")`, and name the template `<TestClass>.<testMethod>.template.html`.

## Possible problems
* If the template file does not exist, an empty one is created and the result is empty.
  Fill it in and run the test again.
* Velocity keeps the template's whitespace and line breaks, so blank lines around `#foreach` and `#if` end up in the output.
  If that makes the output noisy, see [Scrubbers](../Scrubbers.md#top).

## See also
* [Verify HTML](VerifyHtml.md#top)
* [Velocity User Guide](https://velocity.apache.org/engine/2.3/user-guide.html)

---

[Back to User Guide](../README.md#top)
