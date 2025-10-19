package calculator.model;

// 핵심 로직 클래스.
public class StringCalculator {
    private final DelimiterExtractor extractor = new DelimiterExtractor();
    private final Parser parser = new Parser();
    private String input = "";
    private int sum = 0;
    private String customDelimiter = "";

    public StringCalculator(String input) {
        this.input = input;
    }

    public int calculate(){
        String[] strArr;

        if (input != null && !input.isBlank()){
//            System.out.println("input is not empty.");

            if (extractor.hasCustomDelimiter(input)){

                customDelimiter = extractor.getCustomDelimiter(input);
                input = extractor.stripCustomDelimiterHeader(input);

            } else {

                System.out.println("there isn't any custom delimiter");

            }

            strArr = parser.splitByDelimiters(input, customDelimiter);

            for (String s : strArr){
                if (!s.isEmpty()){
                    sum += Integer.parseInt(s);
                }
            }

            return sum;

        } else {
            System.out.println("input is empty");
        }

        return 0;
    }
}