package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Add calculator for String. */
public class StringCalculator {
  public static Data run(Data data) {
    int result = -1;
    try {
      for (String s : data.operands()) {
        result += Integer.parseInt(s);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return new Data(
        data.input(),
        data.delimiters(),
        data.operands(),
        result
    );

    // log
//    System.out.println("     INPUT : \"" + this.input + "\"");
//    System.out.println("     DELIM : \"" + this.delimiter + "\"");

  }
}
