package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        System.out.println("🔢 덧셈할 문자열을 입력해주세요.");
        String input = readLine();

        ArrayList<String> operands = parseOperands(input);
        ArrayList<Integer> numbers = checkValidation(operands);

        System.out.println("결과 : " + calculate(numbers));
    }

    // 구분자 추출 및 피연산자 분리
    private static ArrayList<String> parseOperands(String str) {
        Pattern pattern = Pattern.compile("^//(.*)\\\\n");
        Matcher matcher = pattern.matcher(str);

        String DELIMITER_END = "\\n";
        String delimiter = ",|;";
        String calculateString = str;
        if (matcher.find()) {
            delimiter = matcher.group(1);

            int delimiterEndIndex = str.indexOf(DELIMITER_END);
            calculateString = str.substring(delimiterEndIndex + DELIMITER_END.length());
        }

        ArrayList<String> operands = new ArrayList<>();
        if (calculateString.length() == 1) {
            operands.add(calculateString);
        } else {
            String[] splitArray = calculateString.split(delimiter);
            operands.addAll(Arrays.asList(splitArray));
        }

        return operands;
    }

    // 값 유효성 확인
    private static ArrayList<Integer> checkValidation(ArrayList<String> operands) {
        ArrayList<Integer> numbers = new ArrayList<>();
        for (String operand : operands) {
            int num;
            try {
                num = Integer.parseInt(operand);
            } catch (NumberFormatException e) { //숫자가 아닐 경우 예외 처리
                throw new IllegalArgumentException("유효하지 않은 값입니다.(" + operand + ")");
            }

            // 음수이거나 0일떄 예외 처리
            if (num <= 0) {
                throw new IllegalArgumentException("모든 값은 양수여야 합니다.(" + num + ")");
            }

            numbers.add(num);
        }
        return numbers;
    }

    // 계산
    private static int calculate(ArrayList<Integer> numbers) {
        return numbers.stream().mapToInt(Integer::intValue).sum();
    }
}
