package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;


public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        try {
            String input = Console.readLine();
            int[] nums = toIntArrayWithEmptyAsZero(divide(input));
            System.out.printf("결과 : %d%n", sum(nums));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            throw e;
        }
    }

    /**
     * 커스텀 구분자(//<delimiter>\n) 또는 기본 구분자(, :)로 분리한다.
     *
     * @param input 원본 입력 문자열
     * @return 분리된 토큰 배열
     */
    public static String[] divide(String input) {
        if (input.startsWith("//")) { // 커스텀 구분자가 있다면
            int newlineIndex = input.indexOf("\\n");
            if (newlineIndex == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다. 예: //;\n1;2;3");
            }
            String delimiter = input.substring(2, newlineIndex);
            String numbers = input.substring(newlineIndex + 2);
            return numbers.split(delimiter);
        }
        // 커스텀 구분자가 없다면 -> 기본 구분자(, 또는 :)로 분리
        return input.split("[,:]");
    }

    /**
     * 빈 문자열을 0으로 치환하고 String 배열을 int 배열로 변환한다.
     *
     * @param nums 문자열 배열
     * @return 정수 배열
     */
    public static int[] toIntArrayWithEmptyAsZero(String[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i].isEmpty()) nums[i] = "0";
        }
        return Arrays.stream(nums).mapToInt(Application::parseIntOrThrow).toArray();
    }

    /**
     * 문자열을 정수로 변환하며, 잘못된 형식이나 음수 입력 시 예외를 발생시킨다.
     *
     * @param value 문자열 입력
     * @return 정수값
     * @throws IllegalArgumentException 잘못된 입력일 경우
     */
    private static int parseIntOrThrow(String value) {
        try {
            int num = Integer.parseInt(value);
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
            }
            return num;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 숫자 형식입니다: " + value);
        }
    }

    /**
     * 배열에 있는 숫자들을 더한다.
     * @param nums 정수 배열
     * @return 정수
     */
    public static int sum(int[] nums){
        return Arrays.stream(nums).sum();
    }
}
