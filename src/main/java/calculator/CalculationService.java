package calculator;

import java.util.List;

public class CalculationService {
    StringValidator validator = new StringValidator();
    SeparatorRepository spRepository = new SeparatorRepository();
    NumberRepository numberRepository = new NumberRepository();

    public int calculate(String formula) {
        if (checkingFormula(formula)) {
            saveNumber(formula);
            return calculateNumber(numberRepository);
        }

        return 0;
    }

    public boolean checkingFormula(String formula) {
        for (int i = 0; i < formula.length(); i++) {
            if (validator.validateNumber(formula.charAt(i))) {
                continue;
            }
            if (validator.validateSeparator(formula.charAt(i), spRepository)) {
                continue;
            }
            if (formula.charAt(i) == '/' && formula.charAt(i + 1) == '/') {
                i = validator.validateCustom(formula, i + 2, spRepository) + 1;
            } else {
                throw new IllegalArgumentException();
            }
        }
        return true;
    }

    public void saveNumber(String formula) {
        StringBuffer sb = new StringBuffer();
        int start = 0;
        while (start < formula.length()) {
            if (formula.charAt(start) == '/' && formula.charAt(start + 1) == '/') {
                start = checkingSeparator(formula, start + 2);
            }
            if (spRepository.checkingSeparator(String.valueOf(formula.charAt(start)))) {
                numberRepository.setNumbers(Integer.parseInt(sb.toString()));
                sb = new StringBuffer();
                start++;
                continue;
            }
            sb.append(formula.charAt(start));
            start++;
        }
        numberRepository.setNumbers(Integer.parseInt(sb.toString()));
    }

    private int checkingSeparator(String formula, int start) {
        while (start < formula.length()) {
            if (formula.charAt(start) == '\\' && formula.charAt(start + 1) == 'n') {
                start += 2;
                break;
            }
            start++;
        }
        return start;
    }

    private int calculateNumber(NumberRepository numberRepository) {
        List<Integer> numbers = numberRepository.getNumbers();
        int result = 0;

        for (int n : numbers) {
            result += n;
        }
        return result;
    }
}
