package org.approvaltests;

import com.spun.util.io.FileUtils;
import org.approvaltests.core.ApprovalWriter;
import org.approvaltests.core.Options;
import org.junit.jupiter.api.Test;

import java.io.File;

public class UseCustomWriterTest
{
  @Test
  void useCustomWriter()
  {
    // begin-snippet: use_custom_writer
    Options options = new Options().withWriter((content, opts) -> new CsvWriter((String) content));
    String scores = "alice,90\nbob,85";
    Approvals.verify(scores, options);
    // end-snippet
  }
  // begin-snippet: custom_writer_class
  public static class CsvWriter implements ApprovalWriter
  {
    private final String rows;
    public CsvWriter(String rows)
    {
      this.rows = rows;
    }

    @Override
    public File writeReceivedFile(File received)
    {
      FileUtils.writeFile(received, "name,score\n" + rows + "\n");
      return received;
    }

    @Override
    public String getFileExtensionWithDot()
    {
      return ".csv";
    }
  }
  // end-snippet
}
