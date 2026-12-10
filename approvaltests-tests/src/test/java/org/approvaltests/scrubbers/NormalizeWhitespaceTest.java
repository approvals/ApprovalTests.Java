package org.approvaltests.scrubbers;

import org.approvaltests.Approvals;
import org.approvaltests.core.Options;
import org.junit.jupiter.api.Test;

public class NormalizeWhitespaceTest
{
  @Test
  void normalizeSpaces()
  {
    // begin-snippet: normalize_spaces
    String time = "Meeting at 3:30\u202FPM";
    Approvals.verify(time, new Options(new NormalizeSpacesScrubber()));
    // end-snippet
  }
}
