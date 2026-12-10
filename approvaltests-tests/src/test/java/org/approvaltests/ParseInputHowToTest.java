package org.approvaltests;

import org.approvaltests.utils.parseinput.ParseInput;
import org.junit.jupiter.api.Test;

public class ParseInputHowToTest
{
  @Test
  void parseInputFromApprovedText()
  {
    // begin-snippet: parse_input
    var expected = """
        1 -> 1
        5 -> 101
        9 -> 1001
        """;
    ParseInput.from(expected).withTypes(Integer.class).verifyAll(Integer::toBinaryString);
    // end-snippet
  }
}
