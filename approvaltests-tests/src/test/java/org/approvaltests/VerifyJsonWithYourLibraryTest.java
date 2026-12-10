package org.approvaltests;

import org.junit.jupiter.api.Test;

public class VerifyJsonWithYourLibraryTest
{
  public static class Person
  {
    public String   name;
    public int      age;
    public String[] pets;
    public Person(String name, int age, String... pets)
    {
      this.name = name;
      this.age = age;
      this.pets = pets;
    }
  }
  @Test
  void gson()
  {
    // begin-snippet: verify_json_gson
    Person person = new Person("Max", 30, "cat", "dog");
    JsonApprovals.verifyAsJson(person);
    // end-snippet
  }

  @Test
  void jackson2()
  {
    // begin-snippet: verify_json_jackson2
    Person person = new Person("Max", 30, "cat", "dog");
    JsonJacksonApprovals.verifyAsJson(person);
    // end-snippet
  }

  @Test
  void jackson3()
  {
    // begin-snippet: verify_json_jackson3
    Person person = new Person("Max", 30, "cat", "dog");
    JsonJackson3Approvals.verifyAsJson(person);
    // end-snippet
  }

  @Test
  void xstream()
  {
    // begin-snippet: verify_json_xstream
    Person person = new Person("Max", 30, "cat", "dog");
    JsonXstreamApprovals.verifyAsJson(person);
    // end-snippet
  }
}
