package org.approvaltests;

import org.junit.jupiter.api.Test;

public class VerifyHtmlTest
{
  @Test
  void verifyHtml()
  {
    // begin-snippet: verify_html
    String html = "<html><body><h1>Hello</h1><p>Welcome to ApprovalTests.</p></body></html>";
    Approvals.verifyHtml(html);
    // end-snippet
  }
}
