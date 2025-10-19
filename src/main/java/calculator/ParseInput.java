package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Parse userInput.
 */
public class ParseInput {
    public static Data run(Data data) {
        InputString input = data.input();
        String calTarget = input.extractCalTarget();
        String finalDelimiter = input.extractDelimiter();

        String[] tmp = calTarget.split("[" + finalDelimiter + "]");
        List<String> finalOperands = new ArrayList<>(Arrays.asList(tmp));

        return new Data(
                input,
                new DelimiterString(finalDelimiter),
                new OperandList(finalOperands)
        );
    }
}
