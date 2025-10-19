package calculator.model;

// 핵심 로직 클래스.
public class StringCalculator {
    private final DelimiterExtractor extractor = new DelimiterExtractor();
    private String input = "";

    public StringCalculator(String input) {
        this.input = input;
    }

    public int calculate(){
        String[] strArr;

        if (input != null && !input.isBlank()){
//            System.out.println("input is not empty.");

            if (extractor.hasCustomDelimiter(input)){
                String customDelimiter = "";

                customDelimiter = extractor.getCustomDelimiter(input);
                System.out.println(customDelimiter);

                input = extractor.stripCustomDelimiterHeader(input);
                System.out.println(input);

                strArr = extractor.splitByDelimiters(input);
                for (String s : strArr){
                    System.out.println(s);
                }
            } else {
                System.out.println("there isn't any custom delimiter");
            }
        } else {
            System.out.println("input is empty");
        }

        return 0;
    }
}