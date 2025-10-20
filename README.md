# java-calculator-precourse

1. 사용자의 문자열을 **입력**받는다.

- [x] `덧셈할 문자열을 입력해 주세요.` 시작 안내 문자열 출력한다.
- [x] 사용자로부터 입력 받는다. - `camp.nextstep.edu.missionutils.Console의 readLine()` 활용할 것

2. 사용자의 문자열에서 **구분자를 설정**한다.

- [ ] 커스텀 구분자를 설정 여부 확인한다.
- [ ] 커스텀 구분자가 있을 경우, 구분자를 추출한다.
    - [ ] 구분자가 숫자일 경우, `IllegalArgumentException` 발생 ex. "//1\n112"
    - [ ] 구분자가 하나의 문자가 아닌 경우, `IllegalArgumentException` 발생 ex. "//!!\n1!!2"
- [ ] 커스텀 구분자가 없을 경우, 기본 구분자(`,`,`:`) 설정한다.

3. 사용자의 문자열에서 **숫자를 추출**한다.

- [ ] 2단계에서 얻은 구분자를 기준으로 문자를 추출한다.
    - [ ] 구분자가 문자열을 올바르게 분리하지 못하는 경우, `IllegalArgumentException` 발생 ex. "1", ":", "1::2"
- [ ] 추출한 문자열을 양수로 변환한다.
    - [ ] 숫자가 아닌 문자가 포함된 경우, `IllegalArgumentException` 발생 ex. "1,a"
    - [x] 음수가 포함된 경우, `IllegalArgumentException` 발생 ex. ex. "1,-2", "-1,-2"
    - [ ] 숫자가 Integer 범위를 벗어나는 경우, `IllegalArgumentException` 발생 ex. "1,2147483648"

4. 추출한 숫자들을 **계산**한다.

- [x] 추출한 숫자들을 모두 더한다.
    - [x] 계산 결과가 정수 범위를 넘어갈 경우, `IllegalArgumentException` 발생한다.

5. 계산 결과를 **출력**한다.

- [x] 계산 결과를 `결과 : `와 함께 출력한다.