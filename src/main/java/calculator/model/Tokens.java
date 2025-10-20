package calculator.model;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// 숫자 토큰들을 관리하는 클래스
public final class Tokens {
    // 양수 숫자들의 불변 컬렉션
    private final List<PositiveNumber> numbers;
    
    private Tokens(List<PositiveNumber> numbers) {
        this.numbers = numbers;
    }
    
    // 입력 문자열과 구분자 정규식을 사용하여 Tokens 객체 생성 
   public static Tokens from(String input, String delimiterRegex) {
        if (input == null || input.trim().isEmpty()) {
            return new Tokens(List.of());
        }
        
        String[] tokens = input.split(delimiterRegex);
        List<PositiveNumber> numbers = Arrays.stream(tokens)
            .map(String::trim)                    // 앞뒤 공백 제거
            .filter(token -> !token.isEmpty())    // 빈 토큰 제거
            .map(PositiveNumber::from)            // PositiveNumber로 변환
            .collect(Collectors.toList());
            
        return new Tokens(numbers);
    }
    
    // 포함된 모든 숫자들의 합을 계산 - 각 PositiveNumber 객체의 값을 추출하여 합산
    public int sum() {
        return numbers.stream()
            .mapToInt(PositiveNumber::value)
            .sum();
    }
}
