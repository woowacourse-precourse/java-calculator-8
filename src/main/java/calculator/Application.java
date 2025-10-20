package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String inputString = Console.readLine();
        if (inputString == null) inputString = "";

        String delimRegex = "[,:]"; // 기본 구분자

        if (inputString.startsWith("//")) {
            // 1) 사용자가 "\n"을 문자 그대로 입력한 경우를 실제 개행으로 변환
            inputString = inputString.replace("\\r\\n", "\n")
                    .replace("\\n", "\n")
                    .replace("\r\n", "\n"); // Windows CRLF -> \n

            int nl = inputString.indexOf('\n');

            // 2) 여전히 개행이 없다면(= 첫 줄만 입력됨): 다음 줄을 숫자 본문으로 추가
            if (nl < 0) {
                String numbersLine = Console.readLine(); // 두 번째 줄 읽기
                if (numbersLine == null) {
                    throw new IllegalArgumentException("커스텀 구분자 형식 오류");
                }
                inputString = inputString + "\n" + numbersLine;
                nl = inputString.indexOf('\n');
            }

            String custom = inputString.substring(2, nl);
            if (custom.isEmpty()) throw new IllegalArgumentException("구분자 누락");

            delimRegex = "(?:" + Pattern.quote(custom) + "|,|:)";
            inputString = inputString.substring(nl + 1);
        }

        // 본문이 비어있으면 0
        if (inputString.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        String[] parts = inputString.split(delimRegex, -1);
        int sum = 0;
        for (String p : parts) {
            if (p.isEmpty()) throw new IllegalArgumentException("잘못된 값(연속 구분자 등)");

            // 음수 금지: 숫자 형식은 양의 정수만 허용
            if (!p.matches("\\d+")) {
                throw new IllegalArgumentException("숫자 아님 또는 음수 허용 안함: " + p);
            }

            int val = Integer.parseInt(p);
            if (val < 0) throw new IllegalArgumentException("음수는 허용되지 않습니다: " + p);

            sum += val;
        }

        System.out.println("결과 : " + sum);
    }
}
