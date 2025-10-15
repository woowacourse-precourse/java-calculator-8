package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Separator {

    private List<String> separators = new ArrayList<>(List.of(",", ":"));

    public void addCustomSeparator(String inputString) {
        String customSeparator = extractCustomSeparator(inputString);
        separators.add(customSeparator);
    }

    private String extractCustomSeparator(String inputString) {
        List<String> customSeparatorList = new ArrayList<>();

        for (int i = 2; i < inputString.length(); i++) {
            if (inputString.charAt(i) == '\\' && i + 1 < inputString.length() && inputString.charAt(i + 1) == 'n') {
                break;
            }
            customSeparatorList.add(String.valueOf(inputString.charAt(i)));
        }

        return String.join("", customSeparatorList);
    }

    public Stream<String> stream() {
        return separators.stream();
    }
}
