package org.approvaltests.namer;

import org.approvaltests.Approvals;
import org.junit.jupiter.api.Test;

public class MultipleApprovedFilesTest
{
  @Test
  public void severalFilesInOneTest()
  {
    // begin-snippet: multiple_approved_files
    FileCounter files = Approvals.NAMES.useMultipleFiles();
    Approvals.verify("Dear Ann, your order has shipped.", files.next());
    Approvals.verify("Subject: Order shipped", files.next());
    // end-snippet
  }

  @Test
  public void severalFileTypesInOneTest()
  {
    // begin-snippet: multiple_approved_file_types
    FileCounter files = Approvals.NAMES.useMultipleFiles();
    Approvals.verify("<p>Your order has shipped.</p>", files.next().forFile().withExtension(".html"));
    Approvals.verify("order,status\n1001,shipped", files.next().forFile().withExtension(".csv"));
    // end-snippet
  }
}
