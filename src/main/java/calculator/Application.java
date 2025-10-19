package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    private static final String CUSTOM_SEPERATOR_START = "//";
    private static final String CUSTOM_SEPERATOR_END = "\n";
    private static final String DEFAULT_SEPERATOR = "[,:]";

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String inputStr = readLine();

        inputStr = inputStr.replace("\\n", "\n");

        String[] splittedStrings = separateStr(inputStr);

        int result = add(splittedStrings);

        System.out.println("결과 : " + result);
    }

    //문자열을 구분자로 나누기
    private static String[] separateStr(String inputStr) {
        System.out.println(inputStr);
        if (inputStr.startsWith(CUSTOM_SEPERATOR_START)) {
            //커스텀 구분자 사용
            String separator = getSeperator(inputStr);
            System.out.println(separator);
            String numbers = extractNumbers(inputStr);
            System.out.println(numbers);
            return numbers.split(separator);
        }
        //기본 구분자 사용
        return inputStr.split(DEFAULT_SEPERATOR);
    }

    //커스텀 구분자 추출
    private static String getSeperator(String inputStr) {
        int prefixEndIndex = inputStr.indexOf(CUSTOM_SEPERATOR_END);
        if (prefixEndIndex == -1) {
            throw new IllegalArgumentException("잘못된 구분자 형식입니다.");
        }
        return inputStr.substring(CUSTOM_SEPERATOR_START.length(), prefixEndIndex);
    }

    //구분자 이후 숫자 추출
    private static String extractNumbers(String inputStr) {
        int prefixEndIndex = inputStr.indexOf(CUSTOM_SEPERATOR_END);
        return inputStr.substring(prefixEndIndex + 1);
    }

    //배열에 있는 문자들을 숫자로 바꾸고 숫자들의 합을 구한다.
    private static int add(String[] splittedStrings) {
        int sum = 0;
        for (String s : splittedStrings) {
            if (s.isBlank()) {
                continue;
            }
            int number = Integer.parseInt(s);
            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            sum += number;
        }
        return sum;
    }
}
