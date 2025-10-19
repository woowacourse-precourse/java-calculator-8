package calculator;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        
        InputReader inputReader = new InputReader();
        String input = inputReader.read();
        
        StringSplitter splitter = new StringSplitter();
        String[] tokens = splitter.split(input);
        
        Numbers numbers = new Numbers(tokens);
        long result = numbers.sum();
        
        System.out.println("결과 : " + result);
    }
}
