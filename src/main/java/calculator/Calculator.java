package calculator;

public class Calculator {
    DelimiterFactory delimiterFactory = new DelimiterFactory();

    public int compute(String text){
        String operation = samplingText(text);

        return calculateOperation(refineTextToOperation(operation));
    }

    private String samplingText(String text){
        if(text.startsWith("//")){
            String[] parts = text.split("\\\\n", 2);

            if(parts[0].length() != 3){
                throw new IllegalArgumentException("커스텀 문자는 한 글자여야 합니다.");
            }

            char prefix = parts[0].charAt(2);

            if (Character.isDigit(prefix)){
                throw new IllegalArgumentException("숫자를 구분자로 사용할 수 없습니다.");
            }

            delimiterFactory.saveDelimiter(prefix);

            text = parts[1];
        }

        return text;
    }

    private String refineTextToOperation(String operation){
        StringBuilder expression = new StringBuilder();

        for (char component : operation.toCharArray()) {
            if (!Character.isDigit(component) && !delimiterFactory.isDelimiter(component)) {
                throw new IllegalArgumentException("유효하지 않은 수식입니다.");
            }

            if (delimiterFactory.isDelimiter(component)) {
                expression.append('+');
                continue;
            }

            expression.append(component);
        }

        return expression.toString();
    }

    private int calculateOperation(String operation){

        int result = 0;
        for (String num : operation.split("\\+")) {
            if (!num.isEmpty()) {
                result += Integer.parseInt(num);
            }
        }

        return result;
    }
}
