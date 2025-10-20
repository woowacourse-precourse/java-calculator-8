package calculator.controller;

import calculator.service.CalculateService;

public class CalculateController {
    private final CalculateService calculateService;

    public CalculateController() {
        this.calculateService = new CalculateService();
    }

    public long getSum(String expression) {
        return calculateService.calculate(expression);
    }
}
