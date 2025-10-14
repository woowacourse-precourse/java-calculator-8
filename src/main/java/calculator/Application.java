package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;


public class Application {
    public static void main(String[] args) {
        String input = Console.readLine();
        int[] nums = toIntArrayWithEmptyAsZero(divide(input));
    }

    public static String[] divide(String input){
        return input.split("[,:]");
    }

    public static int[] toIntArrayWithEmptyAsZero(String[] nums){
        for (int i = 0; i < nums.length; i++) {
            if (nums[i].isEmpty()) nums[i] = "0";
        }
        return Arrays.stream(nums).mapToInt(Integer::parseInt).toArray();
    }
}
