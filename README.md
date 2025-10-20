# java-calculator-precourse
## 구현할 기능 목록
- [x] 빈 문자열 입력 시 0 반환
- [x] 기본 구분자(쉼표 `,`, 콜론 `:`)로 분리하여 합산
- [x] 커스텀 구분자 지원: `"//<구분자>\n<숫자들>"` 형식 파싱
- [x] 공백/양끝 공백 처리: 각 토큰 `trim()` 후 숫자 판정
- [x] 양의 정수만 허용(0 이상 or 1 이상 – 과제 정의에 맞춤) / 음수 또는 숫자 아님 → `IllegalArgumentException`
- [x] 큰 수/경계값(예: `Integer.MAX_VALUE` 근처) 처리
- [x] 잘못된 포맷(구분자만 있고 숫자 없음 등) → `IllegalArgumentException`
- [x] `StringAddCalculator.add(String)` 순수 로직 구현
- [x] `Application`에서 입력 받고 결과 출력
