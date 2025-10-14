package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;


public class Application {
    public static void main(String[] args) {
        String input = Console.readLine();
        int[] nums = toIntArrayWithEmptyAsZero(divide(input));
        System.out.println(sum(nums));
    }

    /**
     * 커스텀 구분자(//<delimiter>\n) 또는 기본 구분자(, :)로 분리한다.
     *
     * @param input 원본 입력 문자열
     * @return 분리된 토큰 배열
     */
    public static String[] divide(String input) {
        if (input.startsWith("//")) { // 커스텀 구분자가 있다면
            String delimiter = input.substring(2, input.indexOf("\n"));
            String numbers = input.substring(input.indexOf("\n") + 1);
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
        return Arrays.stream(nums).mapToInt(Integer::parseInt).toArray();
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
