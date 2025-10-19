package calculator.service;

import calculator.utils.Validator;

import java.util.List;

public class CalculatorSumServiceImpl implements CalculatorService {

    @Override
    public Long calculate(List<String> tokens) {
        long sum = 0;

        if (tokens.size() == 1 && tokens.getFirst().isEmpty()) {
            return sum;
        }

        for (String token : tokens) {
            Validator.validateToken(token);
            sum += Long.parseLong(token);
        }

        return sum;
    }
}
