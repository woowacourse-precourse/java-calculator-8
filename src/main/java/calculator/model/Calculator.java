package calculator.model;

import calculator.io.IoView;
import calculator.service.PlusService;
import calculator.validation.ValidationService;

public class Calculator {
    private Separator separator;
    private PlusService plusService;
    private ValidationService validationService;

    public Calculator() {
        this.validationService = new ValidationService();
        this.plusService = new PlusService(validationService);
        this.separator = new Separator(validationService);
    }

    public void run() {
        String input = IoView.input();

        input = validationService.validateInput(input);
        String [] values = separator.separateInput(input);
        long answer = plusService.calculate(values);

        IoView.printAnswer(answer);
    }

}
