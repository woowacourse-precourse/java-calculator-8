package calculator.operation;

import calculator.common.ConvertedNumberList;
import calculator.common.Result;

//숫자 리스트에 대한 연산을 수행하는 인터페이스
public interface Operator {
    Result operate(ConvertedNumberList convertedNumberList);
}