# java-calculator-precourse

---
## 기능 요구 사항

---

- 사용자로부터 문자열 입력 받기
- 쉼표, 콜론을 구분자로 가지는 문자열 합산
- 커스텀 구분자로 된 문자열 입력 받아서 합산

---

### 사용자 입력 예외 케이스

- 입력이 null 인 경우
  - `IllegalArgumentException` 발생
- 공백만 존재하는 경우
  - 예시: `" "`
  - `IllegalArgumentException` 발생
- 음수가 존재하는 경우 
  - `IllegalArgumentException` 발생
- 잘못된 커스텀 구분자로 된 경우
  - 예시: `//;n`
  - `IllegalArgumentException` 발생
- 헤더만 있는 경우
  - 예시: `//\n`
  - `IllegalArgumentException` 발생
- 숫자가 아닌 값이 본문에 있는 경우
  - 예시: `//!\n1!a!2`
  - `IllegalArgumentException` 발생