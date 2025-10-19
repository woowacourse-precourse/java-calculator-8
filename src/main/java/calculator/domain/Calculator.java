package calculator.domain;

public class Calculator {
    public static int calculate(String delimiter, String input) {
        // 빈 값이 입력된 경우
        if (input == null || input.isEmpty()) {
            return 0;
        }

        // 커스텀 문자열 부분 제거
        if (input.startsWith("//")) {
            int startIndex = input.indexOf("\\n");
            input = input.substring(startIndex + 2);
        }

        // 구분자 확인
        String regex = delimiter.equals(",:") ? "[,:]" : java.util.regex.Pattern.quote(delimiter);

        return getSum(input, regex);
    }

    private static int getSum(String input, String regex) {
        String[] numbers = input.split(regex);

        // 숫자 계산
        int sum = 0;
        for (String numStr : numbers) {
            if (numStr.isEmpty()) {
                throw new IllegalArgumentException("잘못된 입력 값: 빈 숫자 항목이 포함되어 있습니다.");
            }

            int num;
            try {
                num = Integer.parseInt(numStr);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 입력 값: '" + numStr + "'");
            }

            if (num <= 0) {
                throw new IllegalArgumentException("0 또는 음수는 입력할 수 없습니다: " + num);
            }

            sum += num;
        }

        return sum;
    }
}
