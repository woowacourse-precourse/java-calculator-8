package calculator.operation;

import calculator.common.ConvertedNumberList;
import calculator.common.Result;

//합연산자 구현체
public class SumOperator implements Operator {
    
    @Override
    public Result operate(ConvertedNumberList convertedNumberList) {
        double sum = convertedNumberList.getValues().stream()
                .mapToDouble(Double::doubleValue)
                .sum();
        return new Result(sum);
    }
}