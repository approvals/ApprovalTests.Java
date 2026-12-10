package org.approvaltests;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.TreeMap;

public class VerifyMapTest
{
  @Test
  void verifyMap()
  {
    // begin-snippet: verify_map
    Map<String, Integer> stock = new TreeMap<>();
    stock.put("apples", 12);
    stock.put("bananas", 0);
    stock.put("cherries", 250);
    Approvals.verify(stock);
    // end-snippet
  }
}
