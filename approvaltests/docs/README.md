<a id="top"></a>

# ApprovalTests

<!-- toc -->
## Contents

  * [Features](#features)
  * [How Tos](#how-tos)
    * [Upgrades](#upgrades)
  * [Reference](#reference)
  * [Configuration](#configuration)
  * [Explanations](#explanations)
  * [Main concepts for ApprovalTests](#main-concepts-for-approvaltests)<!-- endToc -->

## Features

[New Features documented here](Features.md#top)

## How Tos

* use [Printable Wrappers](how_to/PrintableWrappers.md#top)
* use [Parameterized Tests](how_to/ParameterizedTest.md#top)
* use [MachineNameSpecific Tests](how_to/MachineNameSpecificTest.md#top)
* use [OS-specific approved files](how_to/OsSpecificTest.md#top)
* verify [Images](reference/AwtApprovals.md#top)
* remove inconsistent output using [Scrubbers](Scrubbers.md#top)
* [normalize whitespace](how_to/NormalizeWhitespace.md#top) in your output
* have [Consistent Time Zones](how_to/ConsistentTimeZones.md#top) in your tests
* separate and test [Data Access and Rendering](how_to/PatternsForTestingDataAccessAndRendering.md#top)
* show [nulls in verifyAsJson](how_to/ShowNullsInJson.md#top)
* [test a variety of values](reference/CombinationApprovals.md)
* [copy the approve command to the clipboard](how_to/CopyApproveCommandToClipboard.md#top)
* [label combinations](how_to/LabelCombinations.md#top)
* [verify JSON with your JSON library](how_to/VerifyJsonWithYourLibrary.md#top) (Gson, Jackson 2, Jackson 3, XStream)
* [capture .received. files from CI](how_to/CaptureFilesFromCI.md)
* [configure project directory for CI and build tools](how_to/ConfigureProjectDirectory.md)
* [disable automatic script downloads](how_to/DisableScriptDownloads.md)
* Create [customized verify methods](how_to/CreateCustomizedVerifyMethods.md)
* verify [a string or object](how_to/VerifyStringOrObject.md#top)
* verify [a map](how_to/VerifyMap.md#top)
* [parse test inputs from the approved text](how_to/ParseInput.md#top)
* [verify the same result more than once in a test](how_to/VerifyOncePerTest.md#top)
* verify [an exception's message](how_to/VerifyExceptions.md#top)
* verify [a file](how_to/VerifyFile.md#top)
* [use a custom writer](how_to/UseCustomWriter.md#top)
* [report nothing on failure](how_to/ReportNothing.md#top)
* [name approved files with a template](how_to/TemplatedFileNames.md#top)
* [auto approve](how_to/AutoApprove.md#top) new or changed output
* verify [console output](how_to/VerifyConsoleOutput.md#top)
* verify a [JDBC ResultSet](how_to/VerifyResultSet.md#top)
* verify [JSON](how_to/VerifyJson.md#top)
* verify [XML](how_to/VerifyXml.md#top)
* verify [XML with XOM](how_to/VerifyXmlWithXom.md#top)
* verify [pairwise combinations](how_to/VerifyPairwiseCombinations.md#top)
* verify [HTML](how_to/VerifyHtml.md#top)
* verify [binary data](how_to/VerifyBinary.md#top)
* verify a [Velocity template](how_to/VerifyVelocityTemplate.md#top)
* have [several approved files in one test](how_to/MultipleApprovedFilesInOneTest.md#top)
* [Use Inline Approvals](how_to/InlineApprovals.md)
* [Use Inline Approvals in Kotlin](how_to/InlineApprovalsInKotlin.md#top)
* Use [@TestFactory](how_to/UseTestFactory.md)

### Upgrades

* [update from NamerFactory to Options](how_to/UpdateFromNamerFactoryToOptions.md#top)
* [upgrade from 31.2.0 to 31.3.0](how_to/Upgrade.V31.2.0.to.V31.3.0.md#top)
* [upgrade from 31.3.0 to 32.0.0](how_to/Upgrade.V31.3.0.to.V32.0.0.md#top)
* [upgrade from 32.0.0 to 32.1.0](how_to/Upgrade.V32.0.0.to.V32.1.0.md#top)
* [upgrade from 32.1.0 to 32.2.0](how_to/Upgrade.V32.1.0.to.V32.2.0.md#top)

## Reference

* [AWTApprovals](reference/AwtApprovals.md)
* [Feature Map](reference/FeatureMap.md#top)
* [Approval File Names](reference/Naming.md)
* [CombinationApprovals](reference/CombinationApprovals.md)
* [FrontLoadedReporters](reference/FrontLoadedReporter.md)
* [Naming of `.approved.` files](reference/Naming.md)
* [Options](reference/Options.md)
* [PackageSettings](reference/PackageSettings.md)
* [Story Boards](reference/StoryBoard.md)
* [The Verify API](reference/Verify.md)

## Configuration

Configuration of ApprovalTests mainly occurs via @Annotations, PackageSettings, and Options. 
[Read More about it here](Configuration.md#top)

## Explanations
* [Why we don't use checked exceptions](explanations/NoCheckedExceptions.md)
* [Best configuration practices](explanations/BestConfigurationPractices.md)
* [Inline Approvals Workflow](explanations/InlineApprovalsWorkflow.md)
* [Approval Testing Concepts](https://github.com/approvals/ApprovalTests.Documentation/blob/main/explanations/approval_testing.md)
* [Place to modify output](https://github.com/approvals/ApprovalTests.Documentation/blob/main/explanations/creating_output.md)
* [What are Approvals](https://github.com/approvals/ApprovalTests.Documentation/blob/main/explanations/what_are_approvals.md)
* [Overview of Approval Scripts](https://github.com/approvals/ApprovalTests.CommonScripts/blob/main/docs/explanations/overview.md)
* [Benefits of Different Reporters](https://github.com/approvals/ApprovalTests.Documentation/blob/main/explanations/benefits_of_different_reporters.md)


## Main concepts for ApprovalTests

1. **Verify** [verify(object)](reference/Verify.md) is the main pattern to use in ApprovalTests.  
1. **Options** allow you to [configure many aspects of Approvals](reference/Options.md)  
1. **[Reporters](reference/Reporters.md#top)** (often diff tools) are called on test failure to help you determine what went wrong.  
1. **Writers** write to a file  
1. **Namers** figure out what the file should be called and where it is located  

---

**Note:** We are following [Daniele Procida's theory of documentation](https://documentation.divio.com)

[Back to User Guide](README.md#top)
