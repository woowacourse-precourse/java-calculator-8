package calculator.contorollor;

import calculator.constant.CalculatorConstants;
import calculator.model.CalculatorModel;
import calculator.util.CalculatorUtil;
import calculator.validate.InputValidate;
import calculator.view.CalculatorView;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CaculatorControllor {
    public void run() {
        CalculatorView calculatorView = new CalculatorView();
        InputValidate validate = new InputValidate();
        CalculatorModel calculatorModel = new CalculatorModel();
        List<BigDecimal> numbers = new ArrayList<>(0);

        try {
            String input = calculatorView.input().trim();

            if (input.isEmpty()) {
                calculatorView.output(BigDecimal.ZERO);
                return;
            }

            if (!validate.isCustomForm(input)) {
                if (!validate.isDefaultForm(input)) {
                    throw new IllegalArgumentException("입력 형식을 확인해 주세요.");
                }
                if (!validate.isCorrectSeparator(input, CalculatorConstants.DEFAULT_SEPARATOR)) {
                    throw new IllegalArgumentException("구분자를 확인해 주세요.");
                }
            }

            if (!validate.isCorrectCustom(input)) {
                throw new IllegalArgumentException("커스텀 구분자를 확인해주세요.");
            }


        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }

    public List<BigDecimal> getNumbers(String input, String separator) {
        String[] stringNums = CalculatorUtil.splitStringNum(input, separator);
        return CalculatorUtil.toBigDecimal(stringNums);
    }
}
