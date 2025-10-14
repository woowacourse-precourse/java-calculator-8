package calculator.application.port.inbound;

import java.util.List;

public interface NumericDataMapperUseCase {
    List<Integer> toNumericData(List<String> data);
}
