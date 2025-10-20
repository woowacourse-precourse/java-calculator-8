package calculator.parser.util;


import calculator.exception.ExceptionUtils;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import static calculator.exception.IllegalArgumentExceptionEnum.*;

public class TokensToIntConverter {
    public List<Integer> covertToInt(List<String> inputTokens) {
        List<Integer> result = new ArrayList<>();

        for(String token : inputTokens) {
            if(token.matches(".*\\D.*")) {
                ExceptionUtils.throwIllegalArgumentException(INVALID_CHARACTER);
            }

            if(token.isEmpty()) {
                ExceptionUtils.throwIllegalArgumentException(EMPTY_TOKEN);
            }

            BigInteger bigInt = new BigInteger(token);
            if(bigInt.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) > 0
            || bigInt.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) < 0) {
                ExceptionUtils.throwIllegalArgumentException(OUT_OF_RANGE);
            }

            result.add(Integer.parseInt(token));
        }
        return result;
    }
}
