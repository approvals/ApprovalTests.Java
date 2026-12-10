<a id="top"></a>

# How to verify XML
<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)<!-- endToc -->

## Problem
My code produces XML, often as one long unformatted line, and I want to test it. 
I want the output to be easy to read and easy to diff.

## Solution

Pass the XML string to `Approvals.verifyXml`. It pretty-prints the XML before comparing, so each element gets its own line.

<!-- snippet: verify_xml -->
<a id='snippet-verify_xml'></a>
```java
String xml = "<order id=\"42\"><item sku=\"A1\" qty=\"2\"/><item sku=\"B7\" qty=\"1\"/></order>";
Approvals.verifyXml(xml);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyXmlTest.java#L10-L13' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_xml' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The approved file is the formatted XML:

<!-- snippet: VerifyXmlTest.verifyXml.approved.xml -->
<a id='snippet-VerifyXmlTest.verifyXml.approved.xml'></a>
```xml
<?xml version="1.0" encoding="UTF-8"?><order id="42">
  <item sku="A1" qty="2"/>
  <item sku="B7" qty="1"/>
</order>
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyXmlTest.verifyXml.approved.xml#L1-L4' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyXmlTest.verifyXml.approved.xml' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

To format the XML differently, pass your own pretty printer: `Approvals.verifyXml(xml, prettyPrinter)`.

---

[Back to User Guide](../README.md#top)
