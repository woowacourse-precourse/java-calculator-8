package calculator;

import java.util.List;

/**
 * Add calculator for String.
 */
public class StringCalculator {
    public static int run(Data data) {
        List<String> sumTarget = data.operands().value();

        int result = 0;
        try {
            for (String s : sumTarget) {
                int num = Integer.parseInt(s);
                result = Math.addExact(result, num);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException();
        }
        return result;
    }
}
