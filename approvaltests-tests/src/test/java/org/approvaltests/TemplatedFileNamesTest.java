package org.approvaltests;

import org.approvaltests.core.Options;
import org.approvaltests.namer.TemplatedCustomNamer;
import org.junit.jupiter.api.Test;

public class TemplatedFileNamesTest
{
  @Test
  void verifyWithTemplate()
  {
    // begin-snippet: templated_file_names
    String template = "{test_source_directory}/approved_files/{test_file_name}--{test_case_name}.{approved_or_received}.{file_extension}";
    Options options = new Options().forFile().withNamer(TemplatedCustomNamer.create(template));
    Approvals.verify("Hello from a templated name", options);
    // end-snippet
  }
}
