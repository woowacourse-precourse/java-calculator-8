package calculator.model;

// 핵심 로직 클래스.
public class StringCalculator {
    private final DelimiterExtractor extractor = new DelimiterExtractor();
    private final Parser parser = new Parser();

    private String input = "";
    private String customDelimiter = "";

    public StringCalculator(String input) {
        this.input = input;
    }

    public int calculate(){

        if (input == null || input.isBlank()){
            throw new IllegalArgumentException("[Error] 입력값이 없습니다.");
        }

        String[] strArr;
        int sum = 0;

        if (extractor.hasCustomDelimiter(input)){
            customDelimiter = extractor.getCustomDelimiter(input);
            input = extractor.stripCustomDelimiterHeader(input);
        }

        if (!input.matches("-?\\d.*")){
            throw new IllegalArgumentException("[Error] 입력이 숫자로 시작하지 않습니다.");
        }

        parser.validateNumberOfDelimiter(input);    // 구분자가 연속으로 2개 이상인지 확인.
        parser.validateUsageOfDelimiter(input);


        strArr = parser.splitByDelimiters(input, customDelimiter);

        for (String s : strArr){
            if (s.isEmpty()){
                continue;
            }

            int temp = Integer.parseInt(s);

            try {
                validatePositiveNumber(temp);
            } catch (IllegalArgumentException error){
                System.out.println(error.getMessage());
                throw error;
            }

            sum += Integer.parseInt(s);
        }

        return sum;

    }

    public void validatePositiveNumber(int number){
        if (number <= 0){
            throw new IllegalArgumentException("[Error] 양수만 입력할 수 있습니다.");
        }
    }

}