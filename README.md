# java-calculator-precourse

### 1. 기본 구분자 처리 (Default Delimiter Handling)

입력 문자열이 쉼표(`,`) 또는 콜론(`:`)으로 구분된 경우, 각 숫자를 분리하여 합을 반환합니다.

Example: `"1,2:3"` → `6`

---

### 2. 커스텀 구분자 처리 (Custom Delimiter Handling)

커스텀 구분자를 지정할 수 있으며, 커스텀 구분자는 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자를 커스텀 구분자로 사용한다.

Example: `"//;\n1;2;3"` → 6
