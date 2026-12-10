package org.approvaltests;

import org.junit.jupiter.api.Test;

public class VerifyXmlTest
{
  @Test
  void verifyXml()
  {
    // begin-snippet: verify_xml
    String xml = "<order id=\"42\"><item sku=\"A1\" qty=\"2\"/><item sku=\"B7\" qty=\"1\"/></order>";
    Approvals.verifyXml(xml);
    // end-snippet
  }
}
