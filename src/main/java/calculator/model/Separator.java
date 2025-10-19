package calculator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class Separator {

    private List<String> separators = new ArrayList<>(List.of(",", ":"));

    public void addCustomSeparator(String inputString) {
        String customSeparator = extractCustomSeparator(inputString);
        if (customSeparator != null && !customSeparator.isEmpty()) {
            separators.add(customSeparator);
        }
    }

    private String extractCustomSeparator(String inputString) {
        Pattern pattern = Pattern.compile("^//(.+)\\\\n(.*)$");
        Matcher matcher = pattern.matcher(inputString);

        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public Stream<String> stream() {
        return separators.stream();
    }

    public int size(){
        return separators.size();
    }
}
