package calculator.service;

import calculator.validation.ValidationService;

public class PlusService {
    private ValidationService validationService;

    public PlusService(ValidationService validationService) {
        this.validationService = validationService;
    }

    public long calculate(String [] values) {
        long answer=0;
        for(String s : values) {
            answer+=validationService.validateAfterSeparating(s);
        }

        return answer;
    }
}
