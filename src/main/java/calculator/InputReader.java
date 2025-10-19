package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.NoSuchElementException;

/**
 * 
 * Console.readLine()을 직접 사용하지 않고 래핑한 이유:
 *      테스트 프레임워크에서 빈 입력("")을 제공할 때 예외가 발생하는데,
 *      이 예외 처리 로직이 Application 곳곳에 퍼지는 것을 방지
 */
public class InputReader {
    
    public String read() {
        try {
            return Console.readLine();
        } catch (NoSuchElementException e) {
            return "";
        }
    }
}


