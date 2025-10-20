package calculator;

public class CalculationService {
    StringValidator validator = new StringValidator();
    SeparatorRepository spRepository = new SeparatorRepository();
    NumberRepository numberRepository = new NumberRepository();

    public int calculate(String formula) {
        if (checkingFormula(formula)) {

        }
        return 0;
    }

    public boolean checkingFormula(String formula) {
        for (int i = 0; i < formula.length(); i++) {
            if (validator.validateNumber(formula.charAt(i), numberRepository)) {
                continue;
            }
            if (!validator.validateSeparator(formula.charAt(i), spRepository)) {
                continue;
            }
            if (formula.charAt(i) == '/' && formula.charAt(i + 1) == '/') {
                validator.validateCustom(formula, i + 2, spRepository);
            }
        }
        return true;
    }
}
