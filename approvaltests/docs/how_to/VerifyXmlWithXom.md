<a id="top"></a>

# How to verify XML with XOM

<!-- toc -->
## Contents

  * [Problem](#problem)
  * [Solution](#solution)
  * [Possible problems](#possible-problems)
  * [See also](#see-also)<!-- endToc -->

## Problem
My code produces XML as one long unformatted string, and I want to approve it as readable, indented text so diffs are easy to review.

## Solution
Pass the XML string to `XmlXomApprovals.verifyXml()`.
It parses the XML with [XOM](https://xom.nu/), indents it by two spaces, and verifies the result.

<!-- snippet: verify_xml_with_xom -->
<a id='snippet-verify_xml_with_xom'></a>
```java
String xml = "<order id=\"42\"><customer>Ada</customer><items><item sku=\"A1\" qty=\"2\"/></items></order>";
XmlXomApprovals.verifyXml(xml);
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyXmlWithXomTest.java#L10-L13' title='Snippet source file'>snippet source</a> | <a href='#snippet-verify_xml_with_xom' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

The approved file is `VerifyXmlWithXomTest.verifyXmlWithXom.approved.xml`, next to the test:

<!-- snippet: VerifyXmlWithXomTest.verifyXmlWithXom.approved.xml -->
<a id='snippet-VerifyXmlWithXomTest.verifyXmlWithXom.approved.xml'></a>
```xml
<?xml version="1.0" encoding="UTF-8"?>
<order id="42">
  <customer>Ada</customer>
  <items>
    <item sku="A1" qty="2"/>
  </items>
</order>
```
<sup><a href='/approvaltests-tests/src/test/java/org/approvaltests/VerifyXmlWithXomTest.verifyXmlWithXom.approved.xml#L1-L7' title='Snippet source file'>snippet source</a> | <a href='#snippet-VerifyXmlWithXomTest.verifyXmlWithXom.approved.xml' title='Start of snippet'>anchor</a></sup>
<!-- endSnippet -->

## Possible problems
1. XML containing dates, ids or other values that change between runs needs a scrubber, passed through `Options`. See [Scrubbers](../Scrubbers.md#top).
1. If the string is not valid XML, the approved text is the original string followed by an `XML Parsing Error` message.
1. XOM must be on your classpath.
1. `XmlXomApprovals.verifyXml(xml, options)` accepts `Options`, for example to use a different reporter.

## See also
1. [How to verify XML](VerifyXml.md#top)
1. [Scrubbers](../Scrubbers.md#top)

---

[Back to User Guide](../README.md#top)
