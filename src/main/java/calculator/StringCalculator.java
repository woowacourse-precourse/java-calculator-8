package calculator;

/**
 * Add calculator for String.
 */
public class StringCalculator {
    public static Data run(Data data) {
        int result = 0;
        try {
            for (String s : data.operands()) {
                int num = Integer.parseInt(s);
                result = Math.addExact(result, num);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return new Data(data.input(), data.delimiters(), data.operands(), result);
    }
}
