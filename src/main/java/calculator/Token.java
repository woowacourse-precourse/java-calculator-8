package calculator;

public class Token {
    private final String pat;

    public Token(String pat) {
        this.pat = pat;
    }

    public Token addToken(char characterToAdd) {
        return new Token(this.pat + characterToAdd);
    }

    public Token addToken(String characterToAdd) {
        if (!Utils.isChar(characterToAdd)) {
            throw new IllegalArgumentException("토큰에 추가할 수 있는 것은 단일 문자열이어야 합니다.");
        }
        return addToken(characterToAdd.charAt(0));
    }

    @Override
    public String toString() {
        return "["+ pat +"]";
    }
}
