package calculator.contorollor;

import calculator.constant.CalculatorConstants;
import calculator.model.CalculatorModel;
import calculator.model.parser.InputParser;
import calculator.validate.InputValidate;
import calculator.view.CalculatorView;
import java.math.BigDecimal;
import java.util.List;

public class CalculatorController {
    public void run() {
        CalculatorView calculatorView = new CalculatorView();
        InputValidate validate = new InputValidate();
        CalculatorModel calculatorModel = new CalculatorModel();

        try {
            String input = calculatorView.input().trim();
            List<BigDecimal> numbers;

            if (input.isEmpty()) {
                calculatorView.output(BigDecimal.ZERO);
                return;
            }

            if (input.startsWith(CalculatorConstants.CUSTOM_START)) {
                validate.isCustomForm(input);
            } else {
                validate.isDefaultForm(input);
            }

            numbers = new InputParser.Builder().from(input).build().toBigDecimalNumbers();
            calculatorView.output(calculatorModel.add(numbers));

        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            throw e;
        }
    }
}
