package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Delimiter {

    private List<String> delimiters = new ArrayList<>(List.of(",", ":"));

    public void addCustomDelimiters(String numberString) {
        String customDelimiter = extractCustomDelimiter(numberString);
        delimiters.add(customDelimiter);
    }

    private String extractCustomDelimiter(String numberString) {
        List<String> customDelimiterList = new ArrayList<>();

        for (int i = 2; i < numberString.length(); i++) {
            if (numberString.charAt(i) == '\\' && i + 1 < numberString.length() && numberString.charAt(i + 1) == 'n') {
                break;
            }
            customDelimiterList.add(String.valueOf(numberString.charAt(i)));
        }

        return String.join("", customDelimiterList);
    }

    public Stream<String> stream() {
        return delimiters.stream();
    }
}
