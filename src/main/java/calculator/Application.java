package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        // parameters
        String input;
        int result;

        String[] splitters = {",", ":"}; //split keywords
        String[] operands;
        String customSplitter="";

        // read input
        System.out.print("덧셈할 문자열을 입력해 주세요.");
        input = Console.readLine();

        // input 공백 문자 처리
        if ( !input.isEmpty() ) {
            // custom 분할자
            if (input.startsWith("//")) {
                int backSlashIdx = input.indexOf("\\");
                int nIdx = input.indexOf("n");

                if (backSlashIdx == -1 || nIdx - backSlashIdx == -1) {
                    throw new IllegalArgumentException("Invalid custom splitter");
                }

                customSplitter = input.substring(2, backSlashIdx);
                input =  input.substring(nIdx + 1);
            }


            // 정규 표현식을 사용한 문자열 분리
            String reg = String.join("|", splitters);
            if (!customSplitter.isEmpty()) { reg = reg+"|"+customSplitter; }

            operands = input.split(reg);

            result = 0;
            for (String operand : operands) {
                // operand 처리
                String trimmed = operand.trim();
                if (!trimmed.isEmpty() && trimmed.matches("\\d+")) {
                    int trimmed_num = Integer.parseInt(trimmed);

                    if (trimmed_num <= 0) {
                        throw new IllegalArgumentException("값은 양수만 올 수 있습니다.");
                    }

                    result += trimmed_num; // 덧셈

                } else {
                    throw new IllegalArgumentException("값에 공백 혹은 문자열은 존재할 수 없습니다.");
                }
            }

        }
        else {
            result = 0;
        }

        System.out.println("결과 : " + result);
    }
}
