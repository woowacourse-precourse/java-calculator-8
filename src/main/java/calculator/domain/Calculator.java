package calculator.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Calculator {

    private List<Character> delimiterList;

    public Calculator() {
        this.delimiterList = new ArrayList<>();
        this.delimiterList.add(',');
        this.delimiterList.add(':');
    }

    public List<Character> getDelimiterList() {
        return delimiterList;
    }

    public int sum(String userInput) {
        int sum = 0;

        if (userInput.trim().isEmpty()) {
            return 0;
        }

        StringBuilder splitDelimiters = new StringBuilder();
        for (Character delimiter : delimiterList) {
            splitDelimiters.append(Pattern.quote(String.valueOf(delimiter)));
        }

        String[] numbers = userInput.split("[" + splitDelimiters + "]");

        for (String number : numbers) {
            sum += Integer.parseInt(number);
        }
        return sum;
    }

    public void addDelimiter(String customDelimiterInput) {
        for (int i = 2; i < customDelimiterInput.length(); i++) {
            delimiterList.add(customDelimiterInput.charAt(i));
        }
    }
}
