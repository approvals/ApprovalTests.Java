package org.approvaltests;

import org.approvaltests.utils.ConsoleOutput;
import org.junit.jupiter.api.Test;

public class VerifyConsoleOutputTest
{
  @Test
  void verifyConsoleOutput()
  {
    // begin-snippet: verify_console_output
    try (ConsoleOutput console = new ConsoleOutput())
    {
      System.out.println("Hello, World!"); // your code prints
      console.verifyOutput();
    }
    // end-snippet
  }
}
