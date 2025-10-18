package calculator;

/**
 * Add calculator for String.
 */
public class StringCalculator {
    public static int run(Data data) {
        int result = 0;
        try {
            for (String s : data.operands()) {
                int num = Integer.parseInt(s);
                result = Math.addExact(result, num);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
