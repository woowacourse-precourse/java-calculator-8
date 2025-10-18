package calculator.domain.service;

import calculator.domain.entity.Tokens;

public class SumService {
    public long sum(Tokens tokens) {
        long sum = 0L;
        for (String t : tokens.values()) {
            sum += Long.parseLong(t);
        }
        return sum;
    }
}
