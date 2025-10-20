package calculator;

public class StringCalculator {
    public int add(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        return getSum(text);
    }

    private int getSum(String text) {
        int sum = 0;
        for (String num : getSplit(text)) {
            sum += Integer.parseInt(num);
        }
        return sum;
    }

    private String[] getSplit(String text) {
        return text.split("[,:]");
    }
}
