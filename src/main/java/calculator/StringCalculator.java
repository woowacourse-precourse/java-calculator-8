package calculator;

public class StringCalculator {
    private DelimiterValidator validator = new DelimiterValidator();
    private String delimiter = ",|:";

    public int add(String text) {
        if (text.isEmpty()) return 0;

        DelimiterResult result = validator.validate(text);
        this.delimiter = result.getDelimiter();
        String numbers = result.getText();

        String[] tokens = numbers.split(delimiter);
        int sum = 0;
        for (String token : tokens) {
            sum += Integer.parseInt(token);
        }
        return sum;
    }
}
