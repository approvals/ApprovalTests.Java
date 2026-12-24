package org.approvaltests.utils;

import org.junit.jupiter.api.Test;

import java.util.TimeZone;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WithTimeZoneTest
{
  @Test
  void testOverlappingUsesRestoreTheOriginalTimeZone() throws Exception
  {
    TimeZone original = TimeZone.getDefault();
    try
    {
      Thread waiting = new Thread(() -> {
        try (WithTimeZone tz = new WithTimeZone("Asia/Tokyo"))
        {
        }
      });
      try (WithTimeZone tz = new WithTimeZone("Asia/Kolkata"))
      {
        waiting.start();
        while (waiting.getState() != Thread.State.WAITING)
        {
          Thread.sleep(1);
        }
      }
      waiting.join();
      assertEquals(original.getID(), TimeZone.getDefault().getID());
    }
    finally
    {
      TimeZone.setDefault(original);
    }
  }
}
