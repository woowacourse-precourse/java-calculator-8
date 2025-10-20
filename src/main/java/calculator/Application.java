package calculator;

public class Application {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("덧셈할 문자열을 입력해 주세요.\n");
        String input = scanner.nextLine();

        try{
            int sum = 0;

            if (input != null && !input.isEmpty()){
                String[] numberStrings;
                
                Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(input);
                if(matcher.find()){
                    String customDelimiter = matcher.group(1);
                    String numbersText = matcher.group(2);
                    numberStrings = numbersText.split(Pattern.quote(customDelimiter));
                }else{
                    numberStrings = input.split(",|:");
                }

                for(String numberStr : numberStrings){
                    int number = Integer.parseInt(numberStr.trim());

                    if(number < 0){
                        throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                    }
                    sum += number;
                }
            }
            System.out.println("결과 : " + sum);
        }catch(IllegalArgumentException | NumberFormatException e){
            throw new IllegalArgumentException("계산할 값을 입력해 주세요.");
        }finally{
            scanner.close();
        }
    }
}
