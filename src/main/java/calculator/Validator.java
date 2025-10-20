package calculator;

public class Validator {
    public String[] validInput(String input) {

      System.out.println("[DEBUG] RAW input: " + input);
      System.out.println("[DEBUG] RAW length: " + input.length());
      System.out.println("[DEBUG] newline index: " + input.indexOf('\n'));

      //아무것도 입력안했을때
      if (input == null || input.isEmpty() || input.isBlank()) {
        return new String[0];
      }


      //custom 구분자 유효성 검사
      if (input.startsWith("//") && !customValid(input)) {
        throw new IllegalArgumentException();
      }


      String[] tokens = splitTokens(input);
      System.out.println("--- Start Validation ---");
      System.out.println("Tokens: " + java.util.Arrays.toString(tokens));

      for (String token : tokens) {
        token = token.trim();

        //debug
        String trimmedToken = token.trim();
        System.out.println("Checking token: [" + trimmedToken + "]");

        if (token.isEmpty()) {
          throw new IllegalArgumentException("비었다");
        } else if (negativeNumber(token)) {
          throw new IllegalArgumentException("음수임");
        } else if (!isNumeric(token)) {
          throw new IllegalArgumentException("숫자아님");
        }
      }
      System.out.println("--- Validation Success ---");
      return tokens;
    }


  private boolean customValid(String input) {
    int newlineIndex = input.indexOf('\n');
    // '\n'이 없거나 커스텀 구분자 위치가 잘못된 경우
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

  System.out.println("SPLIT: input=[" + input + "], delimiter=[" + splitDelimiter + "]");
 return input.split(splitDelimiter);
}



  // 알파벳 검사
  private boolean isNumeric (String token){
    return token.matches("^[0-9]+$");
  }

  // 음수 검사
  private boolean negativeNumber(String token){
    return token.startsWith("-");
  }

}
