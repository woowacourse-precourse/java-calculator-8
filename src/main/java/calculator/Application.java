
package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;

public class Application {
    private static final boolean DEBUG = false;
    private static void dbg(String msg) { if (DEBUG) System.err.println("[DEBUG] " + msg); }
    private static String show(String s) { return s == null ? "null" : s.replace("\r","\\r").replace("\n","\\n"); }

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        dbg("프로그램 시작");

        String input;
        try {
            dbg("첫 줄 입력 시도");
            input = Console.readLine();
            dbg("첫 줄 입력 성공: \"" + show(input) + "\"");
        } catch (NoSuchElementException e) {
            dbg("첫 줄 입력 실패 → 빈 문자열");
            input = "";
        }

        if (input != null && input.contains("\\n")) {
            input = input.replace("\\n", "\n");
            dbg("리터럴 \\n → 실제 개행 변환: \"" + show(input) + "\"");
        }
        else if (input != null && input.startsWith("//") && !input.contains("\n")) {
            try {
                dbg("둘째 줄 입력 시도");
                String second = Console.readLine();
                dbg("둘째 줄 입력 성공: \"" + show(second) + "\"");
                if (second != null && !second.isEmpty()) {
                    input = input + "\n" + second;
                    dbg("두 줄 결합 결과: \"" + show(input) + "\"");
                }
            } catch (NoSuchElementException ignored) {
                dbg("둘째 줄 없음 → 결합 생략");
            }
        }

        int result;
        try {
            dbg("계산 시작(최종 입력): \"" + show(input) + "\"");
            result = MyCalculator.add(input);
            dbg("계산 완료: " + result);
        } catch (IllegalArgumentException e) {
            dbg("계산 중 IllegalArgumentException");
            throw e;
        }

        System.out.println("결과 : " + result);
        dbg("프로그램 종료");
    }
}