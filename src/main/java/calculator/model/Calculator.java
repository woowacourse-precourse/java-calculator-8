package calculator.model;

public class Calculator {
    public int add(String input){
        if(input.isEmpty()) return 0; // 문자열 입력을 하지 않았을 경우

        String separator = findSeparator(input);
        String text = removeSeparatorInfo(input);
        String[] parts = splitBySeparator(text, separator);
        int[] numbers = toNumbers(parts);
        return getSum(numbers);
    }

    private boolean hasCustomSeparator(String input) {
        return input.contains("//") && input.contains("\\n");
    }

    // 구분자 찾기
    private String findSeparator(String input) {
        String separator = ",:";

        if (hasCustomSeparator(input)) {
            separator += getCustomSeparator(input);
        }
        return separator;
    }

    private String getCustomSeparator(String input) {
        int start = input.indexOf("//") + 2;
        int end = input.indexOf("\\n");
        return input.substring(start, end);
    }

    // 커스텀 구분자 부분 제거
    private String removeSeparatorInfo(String input) {
        if (!hasCustomSeparator(input)) return input;

        String custom = getCustomSeparator(input);
        return input.replace("//" + custom + "\\n", "");
    }


    // 구분자로 분리
    private String[] splitBySeparator(String text, String separator) {
        return text.split("[" + separator + "]");
    }

    // 숫자로 변환
    private int[] toNumbers(String[] parts) {
        int[] result = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            String value = parts[i];

            // 숫자 형식 검사
            if (!value.matches("-?\\d+")) {
                throw new IllegalArgumentException("숫자가 아닙니다: " + value);
            }
            int number = Integer.parseInt(value);

            // 음수 검사
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }
            result[i] = number;
        }
        return result;
    }


    private int getSum(int[] numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
}
