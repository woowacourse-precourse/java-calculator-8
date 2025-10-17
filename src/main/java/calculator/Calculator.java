package calculator;

public class Calculator {

    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        if (text.contains(",") || text.contains(":")) {
            String[] stringNumbers = text.split("[,:]");
            int sum = 0;

            for (String s : stringNumbers) {
                sum += Integer.parseInt(s);
            }

            return sum;
        }

        return Integer.parseInt(text);
    }
}
