package calculator.application.service;

import calculator.application.port.inbound.NumericDataMapperUseCase;
import calculator.interfaces.adapter.outbound.ErrorMessages;

import java.math.BigInteger;
import java.util.List;

public class NumericDataMapperService implements NumericDataMapperUseCase {
    @Override
    public List<Long> toNumericData(List<String> data) {
        return data.stream()
                .map(this::toLong)
                .peek(this::positiveNumberValidate)
                .toList();

    }
    private Long toLong(String data) {
        try {
            new BigInteger(data);
            return Long.parseLong(data);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessages.DELIMITER_ERROR.getMessage());
        }
    }
    private void positiveNumberValidate(long data) {
        if (data <= 0L) {
            throw new IllegalArgumentException(ErrorMessages.POSITIVE_ERROR.getMessage());
        }
    }
}
