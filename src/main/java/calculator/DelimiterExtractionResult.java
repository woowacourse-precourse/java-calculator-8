package calculator;

import java.util.Objects;

/**
 * Delimiter 추출 결과 DTO
 */
public final class DelimiterExtractionResult
{

    private final Delimiter delimiters;
    private final String expression;

    public DelimiterExtractionResult(Delimiter delimiters, String expression)
    {
        this.delimiters = delimiters;
        this.expression = (expression == null) ? "" : expression;
    }


    public Delimiter delimiters() {
        return delimiters;
    }

    public String expression() {
        return expression;
    }

}
