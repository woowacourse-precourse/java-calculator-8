package calculator.model;

public class Numbers {

    private NumberList numberList;
    private Delimiter delimiter = new Delimiter();

    public NumberList numberStringToIntegerList(String numberString) {
        if (numberString.startsWith("//")) {
            delimiter.addCustomDelimiters(numberString);
            numberString = numberString.substring(numberString.indexOf("\\n") + 2);
        }

        numberList = NumberParser.parseInputString(numberString, delimiter);

        return numberList;
    }

}
