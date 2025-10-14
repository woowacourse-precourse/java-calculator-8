package calculator.Valid;

public class DelimiterFormatValid {

    public boolean checkCustomDelimiterFormat(String delimiterFormat) {

        String testStr = addTestDummeData(delimiterFormat);
        String[] split = testStr.split("\n");

        System.out.println(split[0]);

        if(split.length != 2){
            throw new IllegalArgumentException();
        }
        if(!split[0].startsWith("//")){
            throw new IllegalArgumentException();
        }

        return true;
    }

    private String addTestDummeData(String format) {
        String testStr = format.concat("1;2;3");
        return testStr;
    }
}
