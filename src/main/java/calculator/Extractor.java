package calculator;

public class Extractor {

    public String extract(String input, int slashNEndIndex) {

        String customeDelimeterInfoString = input.substring(0, slashNEndIndex);

        return customeDelimeterInfoString
                .replaceFirst("//", "")
                .replace("\\n", "");
    }

}
