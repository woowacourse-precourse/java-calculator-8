package calculator;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            String firstLine = scanner.hasNextLine() ? scanner.nextLine() : "";
            String input = firstLine;
            if (firstLine.startsWith("//")) {
                boolean containsLiteralNewline =
                        firstLine.contains("\\n") || firstLine.indexOf('\n') >= 0;
                if (!containsLiteralNewline && scanner.hasNextLine()) {
                    String secondLine = scanner.nextLine();
                    input = firstLine + "\n" + secondLine;
                }
            }
            int result = StringCalculator.add(input);
            System.out.println("결과 : " + result);
        }
    }
}
