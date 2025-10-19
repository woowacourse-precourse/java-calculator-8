package calculator;

public class Parse {
  public int[] parse(String token){
    int[] numbers = new int[token.length()];

    for (int i = 0; i < token.length(); i++) {
      numbers[i] = Integer.parseInt(token[i]);
    }
    return numbers;
  }
}
