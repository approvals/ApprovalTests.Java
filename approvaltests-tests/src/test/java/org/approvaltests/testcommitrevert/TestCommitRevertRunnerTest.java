package org.approvaltests.testcommitrevert;

import org.approvaltests.Approvals;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.RunWith;
import org.junit.runner.Result;

public class TestCommitRevertRunnerTest
{
  @RunWith(TestCommitRevertRunner.class)
  public static class ExampleTcrTest
  {
    @Test
    public void passes()
    {
    }
  }
  @Test
  public void testRunnerRunsTests()
  {
    // begin-snippet: tcr_runner
    Result result = JUnitCore.runClasses(ExampleTcrTest.class);
    Approvals.verify("tests run: " + result.getRunCount() + ", failures: " + result.getFailureCount());
    // end-snippet
  }
}
