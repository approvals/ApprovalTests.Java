package org.approvaltests;

import org.approvaltests.core.Options;
import org.junit.jupiter.api.Test;

public class VerifyOncePerTestHowToTest
{
  @Test
  void verifyTwiceInOneTest()
  {
    // begin-snippet: allow_multiple_verify_calls
    Approvals.settings().allowMultipleVerifyCallsForThisMethod();
    Approvals.verify("first result");
    Approvals.verify("second result", new Options().forFile().withAdditionalInformation("second"));
    // end-snippet
  }
}
