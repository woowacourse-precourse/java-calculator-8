package calculator.application.port.inbound;

import java.util.List;

public interface NumericDataMapperUseCase {
    List<Long> toNumericData(List<String> data);
}
