package calculator;

public class Pattern {
    private final String pattern;
    private final int length;

    public Pattern(String str){
        if (str == null){
            throw new NullPointerException("str이 null 입니다");
        }

        if (str.isEmpty()){
            throw new IllegalArgumentException("입력값이 없습니다");
        }

        this.pattern = str;
        this.length = str.length();
    }

    public int getLength(){ return this.length; }

    public boolean matchFirst(String input){
        if (input == null){
            throw new NullPointerException("input이 null 입니다");
        }

        if (pattern.length() > input.length()){
            return false;
        }

        for (int i = 0; i < pattern.length(); i++){
            if (pattern.charAt(i) != input.charAt(i)){
                return false;
            }
        }

        return true;
    }

    public int matchIndex(String input, int start){
        if (input == null){
            throw new NullPointerException("입력값이 null 입니다");
        }

        if (start < 0){
            throw new IllegalArgumentException("입력 index가 마이너스 입니다");
        }

        if (start > input.length()){
            throw new IllegalArgumentException("입력값 길이보다 시작인덱스가 더 큽니다");
        }

        char first = pattern.charAt(0);
        int length = input.length() - pattern.length();

        for (int i = start; i <= length; i++){
            if (input.charAt(i) != first) {
                char inputChar = input.charAt(i);
                continue;
            }

            boolean ok = true;
            for (int j = 1; j < pattern.length(); j++) {
                if (pattern.charAt(j) != input.charAt(i + j)){
                    ok = false;
                    break;
                }
            }

            if (ok){
                return i;
            }
        }

        return -1;
    }
}
