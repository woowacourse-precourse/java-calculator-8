package calculator.model.domain;

import static calculator.util.Constants.CUSTOM_DELIMITER_PATTERN;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Delimiters {
    
    private final Set<String> delimiters;
    
    public Delimiters() {
        this.delimiters = new HashSet<>();
        addDefaultDelimiters();
    }
    
    private void addDefaultDelimiters() {
        delimiters.add(",");
        delimiters.add(":");
    }
    
    public String extractCustomDelimiter(String input) {
        Pattern customDelimiterPattern = Pattern.compile(CUSTOM_DELIMITER_PATTERN);
        Matcher matcher = customDelimiterPattern.matcher(input);

        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            delimiters.add(customDelimiter);
            return matcher.group(2);
        }

        return input;
    }
    
    public String getDelimiterPattern() {
        return String.join("|", delimiters.stream()
                .map(Pattern::quote)
                .toArray(String[]::new));
    }
}
