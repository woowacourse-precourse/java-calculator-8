package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.print("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int result = calculate(input);

        System.out.println("결과 : " + result);
    }

    private static int calculate(String input) {
        if (!input.isEmpty()) {
            String delimiter = buildDelimiter(input);
            int[] operands = extractOperands(processOpString(input), delimiter);

            return sumOperands(operands);
        } else {
            return 0;
        }
    }

    private static String buildDelimiter(String input) {
        StringBuilder delimiterRegex = new StringBuilder();
        delimiterRegex.append(",").append("|").append(":");

        if (hasCustomDelimiter(input)) {
            String customDelimiter = processRegex(extractCustomDelimiter(input));
            delimiterRegex.append("|").append(customDelimiter);
        }

        return delimiterRegex.toString();
    }

    private static String processRegex(String delimiter) {
        return delimiter.replaceAll("([\\\\^$.|?*+()\\[\\]{}-])", "\\\\$1");
    }

    private static boolean hasCustomDelimiter(String input) {
        boolean hasDoubleSlash = input.startsWith("//");
        int backSlashIdx = input.indexOf("\\");
        int  nIdx = input.indexOf("n");

        boolean hasNewLine = nIdx - backSlashIdx == 1;

        return  hasDoubleSlash && hasNewLine;
    }

    private static String extractCustomDelimiter(String input) {
        int backSlashIdx = input.indexOf("\\");
        int  nIdx = input.indexOf("n");
        boolean hasNewLine = nIdx - backSlashIdx == 1;

        if (hasNewLine) return input.substring(2, backSlashIdx);
        else throw new IllegalArgumentException("커스텀 구분자 식별 실패");
    }

    private static String processOpString(String input) {
        if (hasCustomDelimiter(input)) {
            int  nIdx = input.indexOf("n");

            return input.substring(nIdx+1);
        } else {
            return input;
        }
    }

    private static int[] extractOperands(String input, String delimiter) {
        String[] operands =  input.split(delimiter);
        int[] result = new int[operands.length];

        for (int i =0 ; i < operands.length; i++) {
            String trimmed = operands[i].trim();
            if (!trimmed.isEmpty() && trimmed.matches("\\d+")) {
                result[i] = Integer.parseInt(trimmed);
            } else {
                throw new IllegalArgumentException("피연산자는 공백 혹은 문자열이 존재해서는 안됩니다.");
            }
        }

        return result;
    }

    private static int sumOperands(int[] operands) {
        int result = 0;

        for (int operand : operands) {
            if  (operand > 0) {
                result += operand;
            } else {
                throw new IllegalArgumentException("피연산자는 양수이어야만 합니다.");
            }
        }

        return result;
    }
}
