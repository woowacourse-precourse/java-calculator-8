package calculator.domain.service;

import calculator.domain.entity.ParsedHeader;
import calculator.domain.entity.Tokens;
import calculator.global.exception.ErrorMessages;
import calculator.global.exception.InvalidFormatException;

public class ValidationService {

    /**
     * 입력 래퍼 검증 - 선행/후행 공백 금지 - 공백만 입력 금지 - 빈 문자열("")은 별도로 허용 (0 반환 케이스)
     */
    public void validateRawInputEnvelope(String raw) {
        if (raw == null) {
            throw new InvalidFormatException(ErrorMessages.CUSTOM_FORMAT_ERROR);
        }
        if (raw.isEmpty()) {
            return;
        }

        if (Character.isWhitespace(raw.charAt(0)) || Character.isWhitespace(raw.charAt(raw.length() - 1))) {
            throw new InvalidFormatException(ErrorMessages.LEADING_TRAILING_WHITESPACE);
        }

        boolean allWhitespace = raw.chars().allMatch(Character::isWhitespace);
        if (allWhitespace) {
            throw new InvalidFormatException(ErrorMessages.ONLY_WHITESPACE);
        }
    }

    /**
     * 헤더 검증 - 커스텀 구분자 내 공백은 허용하되 헤더 포맷 불완전 시 예외 - 헤더만 있고 numbers 없음 → 예외
     */
    public void validateHeader(ParsedHeader header) {
        if (header.custom() == null) {
            return;
        }

        // 헤더만 있고 본문이 비었을 경우
        if (header.numbers() == null || header.numbers().isEmpty()) {
            throw new InvalidFormatException(ErrorMessages.HEADER_ONLY);
        }
    }

    /**
     * 토큰 검증 - 빈 토큰, 내부 공백, 비숫자, 0 또는 음수 금지 - 001 같은 leading zero는 허용
     */
    public void validateTokens(Tokens tokens) {
        for (String token : tokens.values()) {
            if (token.isEmpty()) {
                throw new InvalidFormatException(ErrorMessages.EMPTY_TOKEN);
            }

            if (token.chars().anyMatch(Character::isWhitespace)) {
                throw new InvalidFormatException(ErrorMessages.TOKEN_HAS_WHITESPACE);
            }

            if (!token.matches("\\d+")) {
                throw new InvalidFormatException(ErrorMessages.NON_NUMERIC);
            }

            final long value;
            try {
                value = Long.parseLong(token);
            } catch (NumberFormatException ex) {
                throw new InvalidFormatException(ErrorMessages.OVERFLOW);
            }
            if (value <= 0) {
                throw new InvalidFormatException(ErrorMessages.NON_POSITIVE);
            }
        }
    }
}