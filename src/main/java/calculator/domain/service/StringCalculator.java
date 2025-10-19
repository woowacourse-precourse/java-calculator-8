package calculator.domain.service;

import calculator.domain.entity.ParsedHeader;
import calculator.domain.entity.Tokens;

// 비즈니스 핵심 계산기 (Pure Logic)
public class StringCalculator {

    private final ParsingService parsingService;
    private final ValidationService validationService;
    private final SumService sumService;

    /** 테스트/확장용 DI 생성자 */
    public StringCalculator(ParsingService parsingService,
                            ValidationService validationService,
                            SumService sumService) {
        this.parsingService = parsingService;
        this.validationService = validationService;
        this.sumService = sumService;
    }


    public long add(String input) {
        validationService.validateRawInputEnvelope(input);

        if (input.isEmpty()) return 0L;

        ParsedHeader header = parsingService.parseHeader(input);
        validationService.validateHeader(header);

        Tokens tokens = parsingService.splitNumbers(header);
        validationService.validateTokens(tokens);

        return sumService.sum(tokens);
    }
}
