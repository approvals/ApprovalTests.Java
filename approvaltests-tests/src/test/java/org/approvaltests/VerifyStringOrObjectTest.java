package org.approvaltests;

import org.junit.jupiter.api.Test;

public class VerifyStringOrObjectTest
{
  // begin-snippet: verify_string
  @Test
  void verifyString()
  {
    Approvals.verify("Hello, ApprovalTests!");
  }

  // end-snippet
  // begin-snippet: verify_object
  @Test
  void verifyObject()
  {
    Approvals.verify(java.util.Arrays.asList("apple", "banana", "cherry"));
  }
  // end-snippet
}
