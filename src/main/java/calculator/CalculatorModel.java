package calculator;

import java.util.ArrayList;
import java.util.List;

public class CalculatorModel {

    private final List<String> delimiterList = new ArrayList<>();

    public CalculatorModel() {
        delimiterList.add(",");
        delimiterList.add(":");
    }

    public List<String> getDelimiterList() {
        return delimiterList;
    }
}
