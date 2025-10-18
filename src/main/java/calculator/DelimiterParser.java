package calculator;

public class DelimiterParser {
    private static final String DEFAULT_DELIMITERS = ",:";
    
    public String[] parse(String input) {
        // Handling empty strings
        if (input == null || input.isEmpty()) {
            return new String[]{"0"};
        }
        
        return input.split("[" + DEFAULT_DELIMITERS + "]");
    }
}