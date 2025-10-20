package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Input {
    public String readInput() {
        System.out.println("덧셈할 문자열을 입력해주세요");

        String firstLine = Console.readLine();

        if (firstLine == null || firstLine.isEmpty() || firstLine.isBlank()) {
            return "";
        }

        // 1) 한 줄에 "\n" 문자열이 들어온 경우 → 진짜 개행으로 치환
        if (firstLine.contains("\\n")) {
            return firstLine.replace("\\n", "\n");
        }

        // 2) 실제 개행이 들어온 경우(두 줄 입력)
        if (firstLine.startsWith("//") && firstLine.length() == 3) {
            char custom = firstLine.charAt(2);
            if (Character.isDigit(custom)) {
                // 커스텀 구분자가 숫자면 잘못된 형식으로 간주
                return firstLine; // 그대로 넘겨서 Validator가 예외 던지게 함
            }
            String secondLine = Console.readLine();
            return firstLine + "\n" + secondLine;
        }

        // 3) 일반 입력
        return firstLine;
    }
}
