package calculator.domain;

public final class Expression {
    private final Delimiters delimiters;
    private final Tokens tokens;
    
    public Expression(String input) {
        this.delimiters = Delimiters.from(input);
        String body = delimiters.stripHeader(input);
        this.tokens = Tokens.from(body, delimiters.regex());
    }
    
    public int sum() {
        return tokens.sum();
    }
    
    public boolean isEmpty() {
        return tokens.isEmpty();
    }
    
    public int getTokenCount() {
        return tokens.size();
    }
    
    public Tokens getTokens() {
        return tokens;
    }
    
    public Delimiters getDelimiters() {
        return delimiters;
    }
}
