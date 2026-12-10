package org.approvaltests.namer;

import java.io.File;

import org.approvaltests.Approvals;
import org.approvaltests.core.Options;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledOnOs;
import org.junit.jupiter.api.condition.OS;

class OsSpecificTestTest
{
  @EnabledOnOs(OS.MAC)
  @Test
  void osSpecific()
  {
    // begin-snippet: os_specific_test
    String result = "Path separator: " + File.separator;
    Options options = Approvals.NAMES.asOsSpecificTest();
    Approvals.verify(result, options);
    // end-snippet
  }
}
