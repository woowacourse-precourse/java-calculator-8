package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = Console.readLine();

        int sum = 0;
        if (str == null || str.isBlank()) {
            sum = 0;
            System.out.println("결과 : " + sum);
            return;
        }

        char custom = ',';
        if (str.startsWith("//")) {
            int newlineIndex = str.indexOf("\\n");

            if (newlineIndex >= 0) {
                if (newlineIndex != 3) {
                    throw new IllegalArgumentException("커스텀 구분자는 1글자여야 합니다.");
                }
                custom = str.charAt(2);
                str = str.substring(newlineIndex + 2);
            } else {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }

            if (str.isBlank()) {
                throw new IllegalArgumentException("숫자가 없습니다.");
            }
        }

        int num = 0;
        boolean readingNumber = false;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= '0' && str.charAt(i) <= '9') {
                readingNumber = true;
                num = num * 10 + (str.charAt(i) - '0');
            } else if (str.charAt(i) == ',' || str.charAt(i) == ':' || str.charAt(i) == custom) {
                if (!readingNumber) {
                    throw new IllegalArgumentException("문자로 시작할 수 없습니다.");
                } else {
                    sum += num;
                    num = 0;
                    readingNumber = false;
                }
            } else if (!Character.isWhitespace(str.charAt(i))) {
                throw new IllegalArgumentException("숫자나 구분자 외의 문자가 포함되어 있습니다.");
            }
        }

        if (readingNumber) {
            sum += num;
        }

        System.out.println("결과 : " + sum);
    }
}
