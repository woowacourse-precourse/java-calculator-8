package calculator.model;

public final class Expression {
    private final Delimiters delimiters;
    private final Tokens tokens;
    
    private Expression(String input) {
        this.delimiters = Delimiters.from(input);
        String body = delimiters.stripHeader(input);
        this.tokens = Tokens.from(body, delimiters.regex());
    }
    
    public static Expression from(String input) {
        if (input == null) {
            return new Expression("");
        }
        return new Expression(input);
    }
    
    public int sum() {
        return tokens.sum();
    }
}
