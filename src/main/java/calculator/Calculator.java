package calculator;

public class Calculator {
    DelimiterFactory delimiterFactory;

    public Calculator(){
        delimiterFactory = new DelimiterFactory();
    }

    public int compute(String text){
        String operation = samplingText(text);

        return calculateOperation(operation);
    }

    private String samplingText(String text){
        if(text.startsWith("//")){
            String[] parts = text.split("\\\\n", 2);

            if(parts[0].length() != 3){
                throw new IllegalArgumentException();
            }

            char prefix = parts[0].charAt(2);
            delimiterFactory.saveDelimiter(prefix);

            text = parts[1];
        }

        return text;
    }

    private int calculateOperation(String operation){
        StringBuilder expression = new StringBuilder();

        for (char component : operation.toCharArray()) {
            if (!Character.isDigit(component) && !delimiterFactory.isDelimiter(component)) {
                throw new IllegalArgumentException();
            }

            if (delimiterFactory.isDelimiter(component)) {
                expression.append('+');
            } else {
                expression.append(component);
            }
        }


        String replaced = expression.toString();

        int result = 0;
        for (String num : replaced.split("\\+")) {
            if (!num.isEmpty()) {
                result += Integer.parseInt(num);
            }
        }

        return result;
    }
}
