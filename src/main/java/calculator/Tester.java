package calculator;

import java.util.ArrayList;
import java.util.List;

/** Tests for {@link StringCalculator}. */
public class Tester {
  public static final String ANSI_RESET = "\u001B[0m";
  public static final String ANSI_RED = "\u001B[31m";
  public static final String ANSI_GREEN = "\u001B[32m";
  private static final List<String> allTests = new ArrayList<>();

  static {
    // basic
    allTests.add("");
    allTests.add("-1");
    allTests.add("aa");
    allTests.add("10");
    allTests.add("1,2,3");
    allTests.add("1:2:3");
    allTests.add("1,2:3");
    allTests.add("//;\\n1;2;3");
//
//    // edge
//    allTests.add("2147483647");
//    allTests.add("-2147483648");
//    allTests.add("2147483648");
//    allTests.add("-2147483649");
//    allTests.add("1, 2, 3");
//    allTests.add("1,    2,     3");
//    allTests.add(",1,2,3");
//    allTests.add("1,2,3,");
//    allTests.add(":1:2:3");
//    allTests.add("1,2,3,,");
//    allTests.add(",1");

    // Custom
//    allTests.add("//asdf\\n1asdf2asdf3");
//    allTests.add("//\\n123");
//    allTests.add("// \\n1 2 3");
//    allTests.add("//1\\n12131111111");
//    allTests.add("//1\\n112131111111");
  }

  void run() {
    System.out.println("Test Start...");
    int i = 0;
    for (String input : allTests) {
      String output = "";

      System.out.println("TEST_" + i + ":");
      i++;
      try {
        Data resultData = Application.run(input);
        System.out.println("      INPUT: \"" + resultData.input() + "\"");
        System.out.println("      DELIM: \"" + resultData.delimiters() + "\"");
        System.out.println("     OUTPUT: " + ANSI_GREEN + resultData.result() + ANSI_RESET);
      } catch (Exception e) {
        System.out.println("     OUTPUT: " + ANSI_RED + e.getMessage() + ANSI_RESET);
      }
    }
  }
}
