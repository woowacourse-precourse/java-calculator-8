package calculator;

import java.lang.Integer;
import java.util.ArrayList;

public class ParseInput {
  private String input;
  private String delimiter;
  private ArrayList<String> operands;

  public ParseInput(String input) {
    this.input = input;
    this.delimiter = ",:";
    this.operands = new ArrayList<>();
  }

  boolean checkCustomDelimiter() {
    if (this.input.length() < 6) {
      return false; // it doesn't custom delimiter
    }

    // have to check -> is custom?
    if (this.input.charAt(0) != '/' &&
        this.input.charAt(1) == '/' &&
        this.input.charAt(3) == '\\' &&
        this.input.charAt(4) == 'n') {
        return true; // it has custom delimiter
    }
    return false; // it doesn't custom delimiter
  }

  boolean checkStringsIsDigit(String s) {
    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      if (!Character.isDigit(c)) { return false; }
    }
    return true;
  }

  void run() {
    // 1. check ""
    if (this.input == null) {
      throw new IllegalArgumentException("Input cannot be null");
    }

    // 2. check custom delimiter
    if (checkCustomDelimiter()) {
      // it has custom delimiter
      this.input = this.input.substring(5);
      this.delimiter += this.input.charAt(2);
    }

    // 3. split by delimiters
    String[] tmp = this.input.split("[" + this.delimiter + "]");
    for (String s : tmp) {
      if (!s.isEmpty()) {
        this.operands.add(s);
      }
    }

    // 4. check non-digit: operand
    for (String s : this.operands) {
      if (!checkStringsIsDigit(s)) {
        throw new IllegalArgumentException("can only contain numbers");
      }
    }
  }
}
