package org.approvaltests;

import org.approvaltests.core.Options;
import org.approvaltests.reporters.DiffReporter;
import org.approvaltests.reporters.MultiReporter;
import org.approvaltests.reporters.ReportByOpeningFiles;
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

  @Test
  void verifyHtmlAndOpenInBrowser()
  {
    String html = "<html><body><h1>Hello</h1><p>Welcome to ApprovalTests.</p></body></html>";
    // begin-snippet: verify_html_open_in_browser
    MultiReporter diffAndBrowser = new MultiReporter(new DiffReporter(), new ReportByOpeningFiles());
    Approvals.verifyHtml(html, new Options(diffAndBrowser));
    // end-snippet
  }
}
