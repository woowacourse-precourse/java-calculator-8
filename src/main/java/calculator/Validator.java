package calculator;

public class Validator {

    public String[] validInput(String input) {
      if (input == null || input.isEmpty() || input.isBlank()) {
        return new String[0];
      }

      if (input.startsWith("//") && !isCustomDelimiterValid(input)) {
        throw new IllegalArgumentException();
      }

      String[] tokens = splitTokens(input);

      for (String token : tokens) {
          token = token.trim();

          if (token.isEmpty()) {
              throw new IllegalArgumentException("빈 토큰이 포함되어 있습니다.");
          } else if (isNegative(token)) {
              throw new IllegalArgumentException("음수는 허용되지 않습니다.");
          } else if (!isNumeric(token)) {
              throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
          }
      }

      return tokens;

    }

    private boolean isCustomDelimiterValid(String input) {
        int newlineIndex = input.indexOf('\n');
        if (newlineIndex == -1) {
            return false;
        }

        return newlineIndex >= 3 && input.length() > 4;
    }

    private String[] splitTokens(String input) {
        String splitDelimiter = "[,:]";

        if (input.startsWith("//")) {
            String customDelimiter = input.substring(2, 3);
            splitDelimiter = "[,:]|" + java.util.regex.Pattern.quote(customDelimiter);
            input = input.substring(input.indexOf('\n') + 1);
        }

        return input.split(splitDelimiter);
    }




    private boolean isNumeric (String token){
        return token.matches("^[0-9]+$");
    }

  // 음수 검사
    private boolean isNegative(String token){
        return token.startsWith("-");
    }

}
