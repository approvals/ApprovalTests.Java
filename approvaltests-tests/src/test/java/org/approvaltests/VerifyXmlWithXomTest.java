package org.approvaltests;

import org.junit.jupiter.api.Test;

public class VerifyXmlWithXomTest
{
  @Test
  void verifyXmlWithXom()
  {
    // begin-snippet: verify_xml_with_xom
    String xml = "<order id=\"42\"><customer>Ada</customer><items><item sku=\"A1\" qty=\"2\"/></items></order>";
    XmlXomApprovals.verifyXml(xml);
    // end-snippet
  }
}
