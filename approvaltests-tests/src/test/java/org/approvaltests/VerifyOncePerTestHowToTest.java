package org.approvaltests;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class VerifyOncePerTestHowToTest
{
  @Test
  void twoWaysToTheSameResult()
  {
    List<String> names = Arrays.asList("Ann", "Bob", "Cy");
    // begin-snippet: allow_multiple_verify_calls
    Approvals.settings().allowMultipleVerifyCallsForThisMethod();
    Approvals.verify(String.join(", ", names));
    Approvals.verify(joinWithLoop(names));
    // end-snippet
  }

  private static String joinWithLoop(List<String> names)
  {
    StringBuilder result = new StringBuilder();
    for (String name : names)
    {
      if (result.length() > 0)
      {
        result.append(", ");
      }
      result.append(name);
    }
    return result.toString();
  }
}
