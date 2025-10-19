package calculator.contorollor;

import calculator.constant.CalculatorConstants;
import calculator.model.CalculatorModel;
import calculator.model.parser.InputCustomParser;
import calculator.util.CalculatorUtil;
import calculator.validate.InputValidate;
import calculator.view.CalculatorView;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CaculatorControllor {
    public void run() {
        CalculatorView calculatorView = new CalculatorView();
        CalculatorModel calculatorModel = new CalculatorModel();

        String input = calculatorView.input().trim();
        List<BigDecimal> numbers = new ArrayList<>(0);

        if (InputValidate.isDefaultForm(input)) {
            numbers = getNumbers(input, CalculatorConstants.DEFAULT_SEPARATOR);
        }

        if (InputValidate.isCustomForm(input)) {
            InputCustomParser inputCustomParse = new InputCustomParser(input);
            numbers = inputCustomParse.toBigDecimalNumbers();
        }

        BigDecimal result = calculatorModel.add(numbers);

        calculatorView.output(result);
    }

    public List<BigDecimal> getNumbers(String input, String separator) {
        String[] stringNums = CalculatorUtil.splitStringNum(input, separator);
        return CalculatorUtil.toBigDecimal(stringNums);
    }
}
