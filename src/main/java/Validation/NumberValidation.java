package Validation;

import constant.MessageConstant;
import java.util.List;

public class NumberValidation {
    public void isAllPositive(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number <= 0) {
                throw new IllegalArgumentException(MessageConstant.NOT_POSITIVE_MESSAGE);
            }
        }
    }
}
