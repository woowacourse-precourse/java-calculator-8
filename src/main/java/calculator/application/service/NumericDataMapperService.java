package calculator.application.service;

import calculator.application.port.inbound.NumericDataMapperUseCase;
import calculator.interfaces.adapter.outbound.ErrorMessages;

import java.util.List;

public class NumericDataMapperService implements NumericDataMapperUseCase {
    @Override
    public List<Integer> toNumericData(List<String> data) {
        return data.stream()
                .map(this::toInteger)
                .peek(this::positiveIntegerValidate)
                .toList();

    }
    private Integer toInteger(String data) {
        if (data.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(data);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.DELIMITER_ERROR.getMessage());
        }
    }
    private void positiveIntegerValidate(int data) {
        if (data <= 0) {
            throw new IllegalArgumentException(ErrorMessages.POSITIVE_ERROR.getMessage());
        }
    }
}
