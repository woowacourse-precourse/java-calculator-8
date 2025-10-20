package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;

public class Application {

    public static void main(String[] args) {
        String rawInput = Console.readLine();
        String[] commands = rawInput.split("\\\\n", -1);
        ArrayList<Integer> numbers = new ArrayList<Integer>();

        if (commands.length > 2) {
            // error - "\n"이 2개 이상 있는 경우
            throw new IllegalArgumentException("잘못된 입력입니다.");
        } else {
            String[] numberField = {commands[0]};

            if (commands.length == 2) {
                // 커스텀 구분자가 있을 수 있는 경우
                if (commands[0].substring(0, 2).equals("//")) {
                    String separator = commands[0].substring(2);
                    numberField = commands[1].split(separator, separator.equals("") ? 0 : -1);
                } else {
                    // error - "\n"만 있는 경우
                    throw new IllegalArgumentException("잘못된 입력입니다.");
                }
            }

            if (numberField.length == 1 && numberField[0].equals("")) {
                numbers.add(0);
            } else {
                for (String stringSeparatedByCustomSeparator : numberField) {
                    for (String stringSeparatedByComma : stringSeparatedByCustomSeparator.split(",")) {
                        for (String stringSeparatedByColon : stringSeparatedByComma.split(":")) {
                            if (stringSeparatedByCustomSeparator.trim().equals("")) {
                                // error - 구분자로 나눠진 문자열이 공백인 경우
                                throw new IllegalArgumentException("잘못된 숫자 필드입니다. (1)");
                            }
                            int number = 0;
                            try {
                                number = Integer.parseInt(stringSeparatedByColon);
                            } catch (java.lang.Exception e) {
                                // error - int로 파싱할 수 없는 문자열인 경우
                                throw new IllegalArgumentException("잘못된 숫자 필드입니다. (2)");
                            }
                            if (number <= 0) {
                                // error - 음수인 경우
                                throw new IllegalArgumentException("양수만 입력 가능합니다.");
                            }
                            numbers.add(number);
                        }
                    }
                }
            }
        }

        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        System.out.println("결과 : " + total);
    }
}
