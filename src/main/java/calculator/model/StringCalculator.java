package calculator.model;

public class StringCalculator {
    private static final String default_divider = "[,:]";
    private static final String[] custom_divider_token = {"//", "\\n"};

    public int calculate(String input){
        // 빈 문자열일때 0 반환
        if(input == null || input.isEmpty()){
            return 0;
        }

        String divider = default_divider;

        if(input.contains(custom_divider_token[0])){
            divider = extractCustomDivider(input);
            input = extractNumber(input);
        }

        String[] numbers = input.split(divider);

        int sum = 0;
        for(String number : numbers){
            int temp;
            try {
                temp = Integer.parseInt(number.trim());
                if(temp<0){
                    throw new IllegalArgumentException("negative integer...");
                }
            } catch (Exception e){
                throw new IllegalArgumentException(e);
            }
            sum += temp;
        }

        return sum;
    }
    private String extractCustomDivider(String input){
        int endIndex = input.indexOf(custom_divider_token[1]);
        if(endIndex == -1){
            throw new IllegalArgumentException("커스텀 구분자 형식 오류");
        }
        return default_divider + "|[" + input.substring(custom_divider_token[0].length(), endIndex) + "]";
    }

    private String extractNumber(String input){
        int endIndex = input.indexOf(custom_divider_token[1]);
        return input.substring(endIndex + custom_divider_token[1].length());
    }
}
