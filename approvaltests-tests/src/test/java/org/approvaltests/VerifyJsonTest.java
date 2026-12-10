package org.approvaltests;

import org.junit.jupiter.api.Test;

public class VerifyJsonTest
{
  @Test
  void verifyJson()
  {
    // begin-snippet: verify_json
    String json = "{\"name\":\"Max\",\"age\":30,\"pets\":[\"cat\",\"dog\"]}";
    JsonApprovals.verifyJson(json);
    // end-snippet
  }
}
