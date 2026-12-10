<a id="top"></a>

# How to name approved files with a template

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
My team has its own convention for where approved files live and what they are called, and the default `TestClass.testMethod.approved.txt` next to the test doesn't match it.

## Solution

Describe the file name with a template, and give it to `Options` as the namer.

<!-- snippet: templated_file_names -->
<a id='snippet-templated_file_names'></a>
```java
String template = "{test_source_directory}/approved_files/{test_file_name}--{test_case_name}.{approved_or_received}.{file_extension}";
Options options = new Options().forFile().withNamer(TemplatedCustomNamer.create(template));
Approvals.verify("Hello from a templated name", options);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/TemplatedFileNamesTest.java#L12-L16' title='Snippet source file'>snippet source</a> | <a href='#snippet-templated_file_names' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The approved file is now named from the template.
Relative to `TemplatedFileNamesTest.java`, it is:

`approved_files/TemplatedFileNamesTest--verifyWithTemplate.approved.txt`:

<!-- snippet: TemplatedFileNamesTest--verifyWithTemplate.approved.txt -->
<a id='snippet-TemplatedFileNamesTest--verifyWithTemplate.approved.txt'></a>
```txt
Hello from a templated name
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/approved_files/TemplatedFileNamesTest--verifyWithTemplate.approved.txt#L1-L1' title='Snippet source file'>snippet source</a> | <a href='#snippet-TemplatedFileNamesTest--verifyWithTemplate.approved.txt' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The template fields are:

- `{test_source_directory}`: the directory of the test's source file
- `{relative_test_source_directory}`: that directory, relative to the project
- `{approvals_subdirectory}`: the approvals subdirectory, if one is configured
- `{test_file_name}`: the test class name
- `{test_case_name}`: the test method name
- `{additional_information}`: extra naming information, such as parameters
- `{approved_or_received}`: `approved` or `received`
- `{file_extension}`: the extension, without the dot

The default template is:

<!-- snippet: templated_custom_namer_default_template -->
<a id='snippet-templated_custom_namer_default_template'></a>
```java
public static final String DEFAULT_TEMPLATE = "{test_source_directory}/{approvals_subdirectory}/{test_file_name}.{test_case_name}{additional_information}.{approved_or_received}.{file_extension}";
```
<sup><a href='/approvaltests/src/main/java/org/approvaltests/namer/TemplatedCustomNamer.java#L10-L12' title='Snippet source file'>snippet source</a> | <a href='#snippet-templated_custom_namer_default_template' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems

- Always include `{approved_or_received}`, or the approved and received files get the same name.
- Include `{test_file_name}` and `{test_case_name}`, or different tests will share one file.
- An unknown field, such as `{test_name}`, throws an `IllegalArgumentException`.
- Only the file name changes. The reporter and the comparison work as usual.

## See also

- [Naming](../reference/Naming.md#top)
- [Custom namers](../reference/Options.md#custom-namer)

---

[Back to User Guide](../README.md#top)
