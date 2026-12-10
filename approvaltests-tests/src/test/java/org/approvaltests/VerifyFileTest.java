package org.approvaltests;

import org.junit.jupiter.api.Test;

import java.io.File;

import com.spun.util.io.FileUtils;

public class VerifyFileTest
{
  @Test
  void verifyFile()
  {
    // begin-snippet: verify_file
    File report = new File("target/sales-report.txt");
    FileUtils.writeFile(report, "Total sales: 42\n"); // your code generates the file
    Approvals.verify(report);
    // end-snippet
  }
}
