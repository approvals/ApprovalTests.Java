package org.approvaltests.reporters;

import org.approvaltests.Approvals;
import org.approvaltests.core.Options;
import org.junit.jupiter.api.Test;

public class AutoApproveHowToTest
{
  @Test
  void autoApprove()
  {
    // begin-snippet: auto_approve
    String text = "Hello, World!";
    Approvals.verify(text, new Options().withReporter(new AutoApproveReporter()));
    // end-snippet
  }

  @Test
  void autoApproveWhenEmpty()
  {
    // begin-snippet: auto_approve_when_empty
    String text = "Hello, World!";
    Approvals.verify(text, new Options().withReporter(new AutoApproveWhenEmptyReporter()));
    // end-snippet
  }
}
