package model.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import model.domain.Number;
import model.domain.Numbers;
import model.domain.UserInputString;

public class NumberExtractorService {
    private final UserInputString userInputString;

    private static final String NUMBER_EXTRACTOR_REGEX = "(?<!\\d)(\\d+(\\.\\d+)?)(?!\\d)";

    public NumberExtractorService(UserInputString userInputString) {
        this.userInputString = userInputString;
    }

    public Numbers extractNumbers() {
        Matcher matcher = userInputString.createMatcher(NUMBER_EXTRACTOR_REGEX);
        List<Number> numbers = new ArrayList<>();

        while (matcher.find()) {
            numbers.add(new Number(new BigDecimal(matcher.group())));
        }

        if (numbers.isEmpty()) {
            throw new IllegalArgumentException("숫자를 입력해주세요.");
        }

        return new Numbers(numbers);
    }

}
