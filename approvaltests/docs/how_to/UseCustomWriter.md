<a id="top"></a>

# How to use a custom writer

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
The default way ApprovalTests saves my result to the approved/received file isn't what I need.
I want to control exactly what is written to the file, and what extension it gets.

## Solution

1. Write a class that implements `ApprovalWriter`. It writes the received file and says which extension to use.
2. Pass a factory for it to `Options.withWriter`, and verify with those options.

<!-- snippet: custom_writer_class -->
<a id='snippet-custom_writer_class'></a>
```java
public static class CsvWriter implements ApprovalWriter
{
  private final String rows;
  public CsvWriter(String rows)
  {
    this.rows = rows;
  }

  @Override
  public File writeReceivedFile(File received)
  {
    FileUtils.writeFile(received, "name,score\n" + rows + "\n");
    return received;
  }

  @Override
  public String getFileExtensionWithDot()
  {
    return ".csv";
  }
}
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/UseCustomWriterTest.java#L21-L43' title='Snippet source file'>snippet source</a> | <a href='#snippet-custom_writer_class' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

<!-- snippet: use_custom_writer -->
<a id='snippet-use_custom_writer'></a>
```java
Options options = new Options().withWriter((content, opts) -> new CsvWriter((String) content));
String scores = "alice,90\nbob,85";
Approvals.verify(scores, options);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/UseCustomWriterTest.java#L15-L19' title='Snippet source file'>snippet source</a> | <a href='#snippet-use_custom_writer' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The factory receives the object you verify and the options, and returns your writer. The approved file takes the extension your writer reports:

<!-- snippet: UseCustomWriterTest.useCustomWriter.approved.csv -->
<a id='snippet-UseCustomWriterTest.useCustomWriter.approved.csv'></a>
```csv
name,score
alice,90
bob,85
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/UseCustomWriterTest.useCustomWriter.approved.csv#L1-L3' title='Snippet source file'>snippet source</a> | <a href='#snippet-UseCustomWriterTest.useCustomWriter.approved.csv' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems

- The writer only controls how the received file is written. The approved file is compared with it as is, so anything that changes from run to run needs removing first. See [Scrubbers](../Scrubbers.md#top).
- If you only need a different file extension, use `Options.forFile().withExtension` instead of a writer.
- If you already have a file, verify it directly. See [How to verify a file](VerifyFile.md#top).

## See also

* [How to create a custom reporter](CreateCustomReporter.md#top), to choose which tool shows the diff for your file type

---

[Back to User Guide](../README.md#top)
