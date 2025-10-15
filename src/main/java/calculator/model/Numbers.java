package calculator.model;

public class Numbers {

    private NumberList numberList;
    private Separator separator = new Separator();

    public NumberList numberStringToIntegerList(String numberString) {
        if (numberString.startsWith("//")) {
            separator.addCustomSeparator(numberString);
            numberString = numberString.substring(numberString.indexOf("\\n") + 2);
        }

        numberList = NumberParser.parseInputString(numberString, separator);

        return numberList;
    }

}
