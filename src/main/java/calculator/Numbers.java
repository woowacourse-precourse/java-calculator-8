package calculator;

import java.util.ArrayList;
import java.util.List;

public class Numbers {
    public int getSum(StringsDTO strings) {
        List<Integer> list = getNumbers(strings);

        int sum = 0;
        for (int element : list) {
            sum += element;
        }
        return sum;
    }

    private List<Integer> getNumbers(StringsDTO strings) {
        String[] stringArray = strings.getStrings();
        List<Integer> list = new ArrayList<Integer>();

        for (String element : stringArray) {
            int newInt = Integer.parseInt(element);
            list.add(newInt);
        }

        return list;
    }
}
