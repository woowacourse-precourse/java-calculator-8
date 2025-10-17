package calculator;

public class StringCalculator {
    //기본 구분자
    private static final String DEFAULT_DELIMITER = "[,:]";

    static int splitAndSum(String input) {
        if (input == null || input.isEmpty()) {
            return 0; //F1
        }

        String[] tokens=input.split(DEFAULT_DELIMITER); //F2

        int sum=0;
        for(String t:tokens){
            if (t.isEmpty()) {
                //추후 구현
            }
            sum+=Integer.parseInt(t);

        }
        return sum;
    }
}
