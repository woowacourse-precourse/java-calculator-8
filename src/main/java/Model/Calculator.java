package Model;

import com.sun.nio.sctp.IllegalUnbindException;

import java.util.Arrays;

public class Calculator {
    public static int add(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = ",|:";

        if(input.startsWith("//")) {
            int delimiterIndex = input.indexOf("\\n");
            if (delimiterIndex != -1) {
                delimiter = input.substring(2, delimiterIndex);
                input = input.substring(delimiterIndex + 2);
            } else {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
        }

        String[] tokens = input.split(delimiter);

        int sum = 0;
        // 디버깅 용 출력문
        System.out.println("delimiter : " + delimiter + "token : " + Arrays.toString(tokens));

        for (String token : tokens) {
            try {
                int number = Integer.parseInt(token);
                if (number < 0) {
                    throw new IllegalArgumentException("음수는 허용되지 않습니다.");
                }
                sum += number;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 숫자 형식입니다.");
            }
        }
        return sum;
    }
}
