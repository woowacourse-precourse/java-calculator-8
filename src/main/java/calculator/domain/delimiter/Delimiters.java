package calculator.domain.delimiter;

public class Delimiters {

    private final Delimiter[] delimiters;

    public Delimiters(Delimiter[] delimiters) {
        this.delimiters = delimiters;
    }

    public String[] splitBody(String body){
        StringBuilder patternBuilder = new StringBuilder("[\\Q");
        for (Delimiter d : delimiters) {
            patternBuilder.append(d.getDelimiter());
        }
        patternBuilder.append("\\E]");
        return body.split(patternBuilder.toString(), -1);
    }

}
