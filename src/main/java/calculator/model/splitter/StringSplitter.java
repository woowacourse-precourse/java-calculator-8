package calculator.model.splitter;

import calculator.model.delimiter.DelimiterResolver;
import calculator.model.validation.TokenValidator;
import calculator.model.validation.NumberValidator;

import java.util.ArrayList;
import java.util.List;

public class StringSplitter {

    private final DelimiterResolver delimiterResolver;

    public StringSplitter(DelimiterResolver delimiterResolver) {
        this.delimiterResolver = delimiterResolver;
    }

    public List<Integer> split(String input) {
        SplitPlan plan = delimiterResolver.resolve(input);
        String[] tokens = plan.policy().split(plan.numbers());
        return toPositiveIntegers(tokens);
    }

    private List<Integer> toPositiveIntegers(String[] tokens) {
        List<Integer> out = new ArrayList<>(tokens.length);
        for (String tk : tokens) {
            String t = TokenValidator.requireNonBlankToken(tk);
            out.add(NumberValidator.parseStrictPositive(t));
        }
        return out;
    }
}
