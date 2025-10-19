package calculator.domain;

public class StringCalculator {

    public int add(String input) {
        if(input == null || input.isEmpty()){
            return 0;
        }

        Delimiter d = Delimiter.of(input);
        Parser p = new Parser(d);
        Numbers numbers = p.parse();
        return numbers.sum();
    }

}
