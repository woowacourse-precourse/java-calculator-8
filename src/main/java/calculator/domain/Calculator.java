package calculator.domain;

import java.util.ArrayList;
import java.util.List;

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
            splitDelimiters.append(delimiter);
        }

        String[] numbers = userInput.split("[" + splitDelimiters + "]");

        for (String number : numbers) {
            sum += Integer.parseInt(number);
        }
        return sum;
    }
}
