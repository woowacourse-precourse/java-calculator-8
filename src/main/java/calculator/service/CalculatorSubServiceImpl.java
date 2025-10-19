package calculator.service;

import calculator.utils.Validator;

import java.util.List;

public class CalculatorSubServiceImpl implements CalculatorService {

    @Override
    public Long calculate(List<String> tokens) {
        long diff = 0;

        if (tokens.size() == 1 && tokens.getFirst().isEmpty()) {
            return diff;
        }

        for (String token : tokens) {
            Validator.validateToken(token);
            diff -= Long.parseLong(token);
        }

        return diff;
    }
}
