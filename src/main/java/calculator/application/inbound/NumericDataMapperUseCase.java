package calculator.application.inbound;

import java.util.List;

public interface NumericDataMapperUseCase {
    List<Integer> toNumericData(List<String> data);
}
