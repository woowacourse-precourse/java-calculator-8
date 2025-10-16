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
}
