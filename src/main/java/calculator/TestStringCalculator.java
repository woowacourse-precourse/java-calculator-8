package calculator;

import java.util.ArrayList;
import java.util.List;

/** Tests for {@link StringCalculator}. */
public class TestStringCalculator {
  public static final String ANSI_RESET = "\u001B[0m";
  public static final String ANSI_RED = "\u001B[31m";
  public static final String ANSI_GREEN = "\u001B[32m";
  private static final List<String> allTests = new ArrayList<>();

  static {
    // basic
//    allTests.add("");
//    allTests.add("-1");
//    allTests.add("aa");
//    allTests.add("10");
//    allTests.add("1,2,3");
//    allTests.add("1:2:3");
//    allTests.add("1,2:3");
//    allTests.add("//;\\n1;2;3");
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
    allTests.add("//1\\n12131111111");
    allTests.add("//1\\n112131111111");
  }

  void run() {
      // for testing

    System.out.println("Test Start...");

    int i = 0;
    for (String input : allTests) {
      String output = "";

      System.out.println("TEST_" + i + ":");
//      System.out.println("     INPUT : \"" + input + "\"");
      i++;
      try {
        StringCalculator cal = new StringCalculator(input);
        System.out.println("     OUTPUT: " + ANSI_GREEN + cal.run() + ANSI_RESET);
      } catch (Exception e) {
        System.out.println("     OUTPUT: " + ANSI_RED + e.getMessage() + ANSI_RESET);
      }
    }
  }
}
