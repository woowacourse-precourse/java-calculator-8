package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 아직 계산 로직은 없음(다음 커밋에서 연결)
        if (input == null) {
            // 입력이 null인 경우는 일반적으로 없지만 안전 차원에서 처리
            System.out.println("결과 : 0");
            return;
        }
        // 임시 출력 제거 예정
        System.out.println("결과 : 0");
    }
}