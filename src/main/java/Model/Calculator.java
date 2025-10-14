package Model;

import com.sun.nio.sctp.IllegalUnbindException;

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
                throw new IllegalUnbindException("잘못된 입력입니다.");
            }
        }
    }
}
