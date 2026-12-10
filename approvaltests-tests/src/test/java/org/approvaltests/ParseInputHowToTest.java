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

  @Test
  void parseTwoInputsOfDifferentTypes()
  {
    // begin-snippet: parse_input_two_types
    var expected = """
        3, ab -> ababab
        1, hello -> hello
        2, hi -> hihi
        """;
    ParseInput.from(expected).withTypes(Integer.class, String.class)
        .verifyAll((count, text) -> text.repeat(count));
    // end-snippet
  }
}
