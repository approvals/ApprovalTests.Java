package org.approvaltests.combinations;

import org.junit.jupiter.api.Test;

public class LabelCombinationsTest
{
  @Test
  void labelCombinations()
  {
    // begin-snippet: label_combinations
    Integer[] quantities = {1, 10};
    String[] sizes = {"small", "large"};
    Labels labels = new Labels().withHeader("shippingCost(quantity, size)").withLabels("quantity", "size");
    CombinationApprovals.verifyAllCombinations(
        labels,
        (quantity, size) -> quantity * ("large".equals(size) ? 3 : 2),
        quantities,
        sizes);
    // end-snippet
  }

  @Test
  void withoutLabels()
  {
    Integer[] quantities = {1, 10};
    String[] sizes = {"small", "large"};
    CombinationApprovals
        .verifyAllCombinations((quantity, size) -> quantity * ("large".equals(size) ? 3 : 2), quantities, sizes);
  }
}
