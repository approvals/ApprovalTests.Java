package org.approvaltests.combinations;

import org.junit.jupiter.api.Test;

public class VerifyPairwiseCombinationsTest
{
  @Test
  void verifyPairwiseCombinations()
  {
    // begin-snippet: verify_pairwise_combinations
    String[] browsers = {"Chrome", "Firefox", "Safari"};
    String[] systems = {"Windows", "macOS", "Linux"};
    Integer[] screenWidths = {800, 1280, 1920, 3840};
    CombinationApprovals.verifyBestCoveringPairs(
        (browser, system, width) -> browser + " on " + system + " at " + width + "px",
        browsers,
        systems,
        screenWidths);
    // end-snippet
  }
}
