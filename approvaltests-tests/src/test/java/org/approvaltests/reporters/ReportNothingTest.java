package org.approvaltests.reporters;

import org.approvaltests.Approvals;
import org.approvaltests.core.Options;
import org.junit.jupiter.api.Test;

public class ReportNothingTest
{
  @Test
  void quietReporterForOneVerify()
  {
    // begin-snippet: report_nothing
    String result = "Hello, World!";
    Options options = new Options().withReporter(QuietReporter.INSTANCE);
    Approvals.verify(result, options);
    // end-snippet
  }
}
