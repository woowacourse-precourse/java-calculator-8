package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String s = Console.readLine(); // 구분자와 양수로 구성된 문자열 입력
        int sum = 0; // 숫자의 합

        if (!s.isEmpty()) { // 빈 문자열이 아닐 시

            char[] words = s.toCharArray(); // 각 문자를 담은 배열
            int num = 0; // 첫 번째 숫자의 값 초기화

            if (s.substring(0, 2).equals("//") && s.substring(3, 5).equals("\\n")) { // 커스텀 구분자 지정 시
                char custom = s.charAt(2);
                for (int i = 5; i < words.length; i++) {
                    if (words[i] >= '0' && words[i] <= '9') { // 숫자 추출
                        num *= 10;
                        num += words[i] - '0';
                    } else if (words[i] == custom) { // 구분자 기준으로 숫자 분리
                        sum += num;
                        num = 0;
                    }
                    else { // 잘못된 값 입력
                        throw new IllegalArgumentException();
                    }
                }
            } else { // 쉼표 or 콜론 구분자
                for (char w : words) {
                    if (w >= '0' && w <= '9') { // 숫자 추출
                        num *= 10;
                        num += w - '0';
                    } else if (w == ',' || w == ':') {  // 구분자 기준으로 숫자 분리
                        sum += num;
                        num = 0;
                    }
                    else { // 잘못된 값 입력
                        throw new IllegalArgumentException();
                    }
                }
            }
            sum += num;
        }

        System.out.println("결과 : " + sum); // 결과 값 출력
    }
}
