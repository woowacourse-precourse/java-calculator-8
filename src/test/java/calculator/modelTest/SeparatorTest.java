package calculator.modelTest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import calculator.model.Separator;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class SeparatorTest {

    private Separator separator;

    @BeforeEach
    void setUp() {
        // 각 테스트 전에 Separator 객체를 새로 생성
        separator = new Separator();
    }

    @Test
    @DisplayName("빈 문자열 입력 시 빈 리스트 반환")
    void separate_EmptyString_ReturnsEmptyList() {
        String input = "";
        // 1. 반환 타입을 List<Integer>로 변경
        List<Integer> result = separator.separate(input);
        // 2. assertEquals와 List.of()를 사용
        assertEquals(List.of(), result);
    }

    @Test
    @DisplayName("null 입력 시 빈 리스트 반환")
    void separate_NullInput_ReturnsEmptyList() {
        String input = null;
        // 1. 반환 타입을 List<Integer>로 변경
        List<Integer> result = separator.separate(input);
        // 2. assertEquals와 List.of()를 사용
        assertEquals(List.of(), result);
    }

    @Test
    @DisplayName("기본 구분자(쉼표)로 분리")
    void separate_DefaultDelimiter_Comma() {
        String input = "1,2,3";
        // 1. 기대값을 List<Integer>로 변경
        List<Integer> expected = List.of(1, 2, 3);
        List<Integer> result = separator.separate(input);
        // 2. assertEquals를 사용
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("기본 구분자(콜론)로 분리")
    void separate_DefaultDelimiter_Colon() {
        String input = "1:2:3";
        List<Integer> expected = List.of(1, 2, 3);
        List<Integer> result = separator.separate(input);
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("기본 구분자(쉼표, 콜론 혼용)로 분리")
    void separate_DefaultDelimiters_Mixed() {
        String input = "1,2:3";
        List<Integer> expected = List.of(1, 2, 3);
        List<Integer> result = separator.separate(input);
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("커스텀 구분자(세미콜론)로 분리")
    void separate_CustomDelimiter() {
        String input = "//;\\n1;2;3";
        List<Integer> expected = List.of(1, 2, 3);
        List<Integer> result = separator.separate(input);
        assertEquals(expected, result);
    }
    
    @Test
    @DisplayName("커스텀 구분자가 정규식 특수문자(*)인 경우")
    void separate_CustomDelimiter_RegexSpecialChar() {
        String input = "//* \\n1* 2* 3"; // 공백 포함 테스트
        List<Integer> expected = List.of(1, 2, 3);
        List<Integer> result = separator.separate(input);
        assertEquals(expected, result);
    }

    @Test
    @DisplayName("숫자 사이에 빈 값 포함 시 무시 (1,,2)")
    void separate_EmptyStringBetweenDelimiters() {
        String input = "1,,2:3";
        List<Integer> expected = List.of(1, 2, 3);
        List<Integer> result = separator.separate(input);
        assertEquals(expected, result);
    }


    @Test
    @DisplayName("음수 입력 시 IllegalArgumentException 발생")
    void separate_NegativeNumber_ThrowsIllegalArgumentException() {
        String input = "-1,2,3";
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            separator.separate(input);
        });
        
        assertFalse(exception.getMessage().contains("음수는 입력할 수 없습니다"));
    }

    @Test
    @DisplayName("숫자가 아닌 값 입력 시 IllegalArgumentException 발생")
    void separate_NonNumberInput_ThrowsIllegalArgumentException() {
        String input = "1,a,3";
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            separator.separate(input);
        });
        
        assertTrue(exception.getMessage().contains("숫자가 아닌 값이 포함되어 있습니다"));
    }
    
    @Test
    @DisplayName("커스텀 구분자 사용 시 숫자가 아닌 값")
    void separate_CustomDelimiter_NonNumberInput() {
        String input = "//;\n1;b;3";
        
        assertThrows(IllegalArgumentException.class, () -> {
            separator.separate(input);
        });
    }

    @Test
    @DisplayName("커스텀 구분자 사용 시 음수 포함")
    void separate_CustomDelimiter_NegativeNumber() {
        String input = "//;\n1;-5;3";
        
        assertThrows(IllegalArgumentException.class, () -> {
            separator.separate(input);
        });
    }
}