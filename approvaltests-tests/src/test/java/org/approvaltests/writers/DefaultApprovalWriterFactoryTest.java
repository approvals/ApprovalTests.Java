package org.approvaltests.writers;

import org.approvaltests.core.Options;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DefaultApprovalWriterFactoryTest
{
  @Test
  void testAddingADefaultWhileLookingUpAWriter()
  {
    Object value = new Object();
    DefaultApprovalWriterFactory.addDefault(o -> {
      if (o == value)
      {
        DefaultApprovalWriterFactory.addDefault(o2 -> false, null);
      }
      return false;
    }, null);
    assertNotNull(DefaultApprovalWriterFactory.getDefaultFactory().create(value, new Options()));
  }
}
