package calculator.app;

import calculator.common.Result;
import calculator.common.Token;
import calculator.common.ParsedHeader;
import calculator.common.ConvertedNumberList;
import calculator.conversion.ConversionPolicy;
import calculator.operation.Operator;
import calculator.parsing.header.HeaderParsingPolicy;
import calculator.parsing.body.ScanningPolicy;

// 문자열계산기 파이프라인
public class CalculatorPipeline implements CalculatorService {
    private final HeaderParsingPolicy headerParsingPolicy;
    private final ScanningPolicy scannningPolicy;
    private final ConversionPolicy conversionPolicy;
    private final Operator operator;
    
    public CalculatorPipeline(HeaderParsingPolicy headerParsingPolicy,
                             ScanningPolicy scanningPolicy,
                             ConversionPolicy conversionPolicy,
                             Operator operator) {
        this.headerParsingPolicy = headerParsingPolicy;
        this.scannningPolicy = scanningPolicy;
        this.conversionPolicy = conversionPolicy;
        this.operator = operator;
    }
    
    @Override
    public Result calculate(String input) {
        // 1. 빈 입력 체크
        if (input == null) {
            return new Result(0);
        }
        
        // 2.헤더 파싱
        ParsedHeader parsedHeader = headerParsingPolicy.parse(input);
        
        // 3.문자열 토큰으로 분리
        Token token = scannningPolicy.scan(parsedHeader);
        
        // 4.토큰을 숫자로 변환 및 검증
        ConvertedNumberList convertedNumberList = conversionPolicy.convert(token);
        
        // 5.연산 수행
        return operator.operate(convertedNumberList);
    }
}
