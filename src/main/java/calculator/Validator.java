package calculator;

public class Validator {
    public String[] validInput(String input) {

      //아무것도 입력안했을때
      if (input.isEmpty()) {
        return new String[0];
      }
      //custom 구분자 유효성 검사
      if (input.startsWith("//") && !customValid(input)) {
        throw new IllegalArgumentException();
      }


      String[] tokens = splitTokens(input);

      for (String token : tokens) {
        if (token.isEmpty()) {
          throw new IllegalArgumentException();
        } else if (containsAlphabet(token)) {
          throw new IllegalArgumentException();
        }  else if (containsSpecialCharacter(token)) {
          throw new IllegalArgumentException();
        } else if (negativeNumber(token)) {
          throw new IllegalArgumentException();
        }
      }
      return tokens;
    }


private boolean customValid(String input) {
  // "//;\n1;2;3" 같은 형식만 유효
  // 구분자 선언 뒤에 \n이 있는지 확인
  int newline = input.indexOf('\n');
  return newline == 4 || newline == 3;
  }

private String[] splitTokens(String input) {
  String splitDelimiter = "[,:]";
  if (input.startsWith("//")) {
    String customDelimiter = input.substring(2, 3);
    splitDelimiter = customDelimiter;
    input = input.substring(input.indexOf("\n") + 1);
  }
 return input.split(splitDelimiter);
}



  // 알파벳 검사
  private boolean containsAlphabet (String token){
    return token.matches(".*[a-zA-Z]+.*");
  }

  // 특수문자 검사
  private boolean containsSpecialCharacter (String token){
    return token.matches(".*[^0-9]+.*");
  }

  // 음수 검사
  private boolean negativeNumber(String token){
    return token.startsWith("-");
  }

}
