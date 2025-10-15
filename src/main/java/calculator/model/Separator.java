package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Separator {

    private List<String> separators = new ArrayList<>(List.of(",", ":"));

    public void addCustomSeparator(String numberString) {
        String customSeparator = extractCustomSeparator(numberString);
        separators.add(customSeparator);
    }

    private String extractCustomSeparator(String numberString) {
        List<String> customSeparatorList = new ArrayList<>();

        for (int i = 2; i < numberString.length(); i++) {
            if (numberString.charAt(i) == '\\' && i + 1 < numberString.length() && numberString.charAt(i + 1) == 'n') {
                break;
            }
            customSeparatorList.add(String.valueOf(numberString.charAt(i)));
        }

        return String.join("", customSeparatorList);
    }

    public Stream<String> stream() {
        return separators.stream();
    }
}
