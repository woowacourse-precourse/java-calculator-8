package calculator.config;

import calculator.application.CalculatorPrinter;
import calculator.application.CalculatorReader;
import calculator.application.Printer;
import calculator.application.Reader;

public class AppConfig {

    public Printer printer() {
        return new CalculatorPrinter();
    }

    public Reader reader() {
        return new CalculatorReader();
    }
}
