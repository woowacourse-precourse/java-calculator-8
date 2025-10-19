package calculator;

import calculator.app.CalculatorPipeline;
import calculator.app.CalculatorService;
import calculator.format.ResultFormatter;
import calculator.operation.Operator;
import calculator.operation.SumOperator;
import calculator.format.IntegerResultFormatter;
import calculator.conversion.ConversionPolicy;
import calculator.conversion.PositiveIntegerPolicy;
import calculator.parsing.header.HeaderParsingPolicy;
import calculator.parsing.header.MultiCharacterPolicy;
import calculator.parsing.body.ScanningPolicy;
import calculator.parsing.body.RegexScanningPolicy;

//모든 의존성 주입을 관리하는 설정 클래스
public class AppConfig {
    // 계산기 서비스 의존성 주입을 위한 세팅
    public CalculatorService calculatorService() {
        return new CalculatorPipeline(
            headerParsingPolicy(),
            scanningPolicy(),
            conversionPolicy(),
            operator()
        );
    }

    // 헤더에 단일 문자, 다중 문자 허용할지에 대한 정책 결정
    public HeaderParsingPolicy headerParsingPolicy() {
        return new MultiCharacterPolicy();
    }

    // 스캐닝 방식에 대한 정책 (정규식 방법으로 나중에 안될거같으면 바꾸기)
    public ScanningPolicy scanningPolicy() {
        return new RegexScanningPolicy();
    }

    // 양의 정수만 허용하는 정책 (나중에 양의 실수만 허용하는 정책이면 갈아끼기 편함)
    public ConversionPolicy conversionPolicy() {
        return new PositiveIntegerPolicy();
    }

    // 덧셈 연산자만 사용하는 정책(나중에는 곱셈 뺄셈으로 바꿀때 편리)
    public Operator operator() {
        return new SumOperator();
    }

    // 결과 출력 형식 (정수 정책이면 정수 형식, 실수 정책이면 실수 형식)
    public ResultFormatter resultFormatter() {
        return new IntegerResultFormatter();
    }
}
