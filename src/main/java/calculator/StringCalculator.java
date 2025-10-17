package calculator;

import java.util.regex.Pattern;

/**
 * 문자열 덧셈 계산기. - 쉼표(,) 또는 콜론(:)으로 구분된 숫자를 더한다. - 커스텀 구분자: "//{구분자}\n{숫자들}" 형식
 * - 잘못된 입력은 IllegalArgumentException을 던진다.
 */

public class StringCalculator {

    /**
     * 문자열을 파싱해 숫자의 합을 반환한다.
     *
     * @param input 사용자가 입력한 문자열
     * @return 숫자의 총합
     * @throws IllegalArgumentException 잘못된 입력일 경우
     */

    public int add(String input) { // 문자열을 받아 숫자들의 합을 계산하는 진입 메서드
        if (input == null || input.isEmpty()) { // 입력이 null 또는 빈 문자열이면
            return 0; // 요구사항: 0 반환
        }

        String trimmed = input.trim(); // 앞뒤 공백 제거(안정성)

        // 콘솔에서 "\n"(역슬래시+n)로 입력되는 경우를 실제 개행 문자로 변환(수동 실행 호환성)
        trimmed = trimmed.replace("\\n", "\n");

        String delimiterPattern = "[,:]"; // 기본 구분자 정규식: 쉼표 또는 콜론
        if (trimmed.startsWith("//")) { // 커스텀 구분자 형식이면(//로 시작)
            int newlineIndex = trimmed.indexOf('\n'); // \n 위치 찾기(구분자 정의와 본문 경계)
            validateCustomDelimiterFormat(newlineIndex); // 포맷 검증(//x\n 형태인지 확인)

            String customDelimiter = trimmed.substring(2, newlineIndex); // //와 \n 사이의 구분자 추출
            if (customDelimiter.length() != 1) { // 한 글자 구분자만 허용(요구사항)
                throw new IllegalArgumentException("구분자는 한 글자여야 합니다.");
            }
            delimiterPattern = // 최종 구분자 패턴: 커스텀 OR 기본(쉼표/콜론)
                    Pattern.quote(customDelimiter) + "|[,:]";
            trimmed = trimmed.substring(newlineIndex + 1); // \n 이후의 본문 숫자 영역만 남기기
        }

        String[] tokens = trimmed.split(delimiterPattern, -1); // 구분자로 분리(-1: 빈 토큰도 보존)
        return sumTokens(tokens); // 분리된 토큰 합산
    }

    private void validateCustomDelimiterFormat(int newlineIndex) { // 커스텀 구분자 포맷 검증
        if (newlineIndex <= 2) { // // 바로 뒤에 \n이면 구분자 없음 → 잘못된 형식
            throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
        }
    }

    private int sumTokens(String[] tokens) { // 토큰 배열의 합을 계산
        int sum = 0; // 누적 합
        for (String token : tokens) { // 각 토큰 순회
            if (token.isEmpty()) { // 빈 토큰(구분자 연속 등) 발견 시
                throw new IllegalArgumentException("빈 숫자가 존재합니다.");
            }

            int number = parsePositiveInteger(token); // 숫자 형식/값 검증 후 정수로 변환
            sum += number; // 누적
        }
        return sum; // 합 반환
    }

    private int parsePositiveInteger(String token) { // 문자열이 양의 정수인지 검증 후 반환
        for (int i = 0; i < token.length(); i++) { // 각 문자 검사
            char c = token.charAt(i); // 현재 문자
            if (c < '0' || c > '9') { // 숫자(0~9) 아니면
                throw new IllegalArgumentException("숫자가 아닌 문자가 포함되어 있습니다: " + token);
            }
        }

        int number = Integer.parseInt(token); // 정수 변환(형식 검증 통과했으므로 안전)
        if (number <= 0) { // 0 또는 음수는 금지(요구사항: 양수만)
            throw new IllegalArgumentException("0 또는 음수는 입력할 수 없습니다: " + token);
        }
        return number; // 검증된 양의 정수 반환
    }
}
