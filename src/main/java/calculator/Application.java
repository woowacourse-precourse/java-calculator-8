package calculator;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Application {

    public static void main(String[] args) {
        try {
            runCalculator();
        } catch (Exception e) {
            // 예외 발생 시 메시지만 출력하고 프로그램 종료
            System.out.println("오류: " + e.getMessage());
        }
    }

    private static void runCalculator() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("덧셈할 문자열을 입력해주세요. (예: 1,2:3)");

        String userInput = scanner.nextLine();
        int[] arrayUserInput;
        String numberLine;

        if (userInput == null || userInput.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        // 커스텀 구분자만 있고 숫자가 없으면 예외
        if (userInput.startsWith("//") && !userInput.contains("\n")) {
            throw new IllegalArgumentException("커스텀 구분자만 입력되었습니다 : " + userInput);
        }

        // 커스텀 구분자가 있는 경우
        if (userInput.startsWith("//") && userInput.contains("\n")) {
            int start = 2;
            int end = userInput.indexOf("\n");
            String customDelimiter = userInput.substring(start, end);

            if (customDelimiter.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자를 입력해주세요");
            }

            numberLine = userInput.substring(end + 1);
            arrayUserInput = splitDelimiters(numberLine, customDelimiter);
        } else {
            // 기본 구분자 사용
            numberLine = userInput;
            arrayUserInput = splitDelimiters(numberLine);
        }

        // 결과 출력
        System.out.printf("결과: %d%n", arrSum(arrayUserInput));
    }

    private static int[] splitDelimiters(String numberLine) {
        return splitDelimiters(numberLine, "[,:]");
    }

    private static int[] splitDelimiters(String numberLine, String delimiter) {
        if (numberLine.isEmpty()) return new int[]{};

        String escapedDelimiter = delimiter.equals("[,:]") ? "[,:]" : Pattern.quote(delimiter);
        String[] stringNumbers = numberLine.split(escapedDelimiter);
        int[] numbers = new int[stringNumbers.length];

        for (int i = 0; i < stringNumbers.length; i++) {
            String trimmedNumber = stringNumbers[i].trim();
            if (trimmedNumber.matches("\\d+")) {
                numbers[i] = Integer.parseInt(trimmedNumber);
            } else {
                throw new IllegalArgumentException(
                        "잘못된 입력이 포함되어 있습니다. 양수만 더할 수 있습니다: " + stringNumbers[i]);
            }
        }

        return numbers;
    }

    private static int arrSum(int[] numbers) {
        int sum = 0;

        for (int number : numbers) {
            if (number <= 0) {
                throw new IllegalArgumentException("음수 또는 0은 허용되지 않습니다: " + number);
            }
            sum += number;
        }

        return sum;
    }
}