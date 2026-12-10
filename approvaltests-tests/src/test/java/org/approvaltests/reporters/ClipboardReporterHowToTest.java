package org.approvaltests.reporters;

import org.approvaltests.Approvals;
import org.approvaltests.core.Options;
import org.junit.jupiter.api.Test;

public class ClipboardReporterHowToTest
{
  @Test
  void copyApproveCommandToClipboard()
  {
    // begin-snippet: clipboard_reporter
    Options options = new Options().withReporter(new ClipboardReporter());
    String command = ClipboardReporter.getAcceptApprovalText("MyTest.received.txt", "MyTest.approved.txt", false);
    Approvals.verify(command, options);
    // end-snippet
  }
}
