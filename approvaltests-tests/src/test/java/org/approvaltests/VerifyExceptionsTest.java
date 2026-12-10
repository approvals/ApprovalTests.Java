package org.approvaltests;

import org.junit.jupiter.api.Test;

public class VerifyExceptionsTest
{
  @Test
  void verifyException()
  {
    // begin-snippet: verify_exception
    Approvals.verifyException(() -> Integer.parseInt("not a number"));
    // end-snippet
  }
}
