package org.approvaltests.velocity;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class VerifyVelocityTemplateTest
{
  @Test
  public void verifyTemplate()
  {
    // begin-snippet: verify_velocity_template
    List<String> items = Arrays.asList("apples", "bread", "cheese");
    VelocityApprovals.verify(context -> context.put("items", items));
    // end-snippet
  }
}
