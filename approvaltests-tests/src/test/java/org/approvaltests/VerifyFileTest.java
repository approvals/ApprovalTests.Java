package org.approvaltests;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.StringReader;

import com.spun.util.io.FileUtils;

public class VerifyFileTest
{
  @Test
  void verifyFile()
  {
    File report = FileUtils.saveToFile("report_", ".txt", new StringReader("Total sales: 42"));
    // begin-snippet: verify_file
    Approvals.verify(report);
    // end-snippet
  }
}
