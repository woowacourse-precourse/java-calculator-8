# 문자열 덧셈 계산기

---

## 요구사항
### 기능
- 구분자를 기준으로 분리한 숫자들의 합을 반환
  - 구분자는 기본으로 쉼표(,)와 콜론(:)으로 구분
  - 기본 구분자 외에 커스텀 구분자를 지정 가능 
    - "//;\n1;2;3"과 같이 입력하면 세미콜론(;)을 구분자로 사용하여 숫자 구분

### 주요 사항
- 입력은 camp.nextstep.edu.missionutils.Console의 `readLine()`을 사용
- 잘못된 값을 입력받으면 ``IllegalArgumentException`` 예외 발생 후 어플리케이션 종료
---
## 패키지 구조

```
src
 └─ main
    └─ java
       └─ calculator
          ├─ Application.java          // 프로그램 실행 (Console 입출력)
          ├─ Calculator.java           // 전체 흐름 (구분자 처리 -> 입력 검증 -> 숫자 리스트 추출 -> 덧셈 메소드)
          ├─ parser
          │   └─ StringParser.java     // 문자열 → 숫자 리스트
          └─ validator
              └─ InputValidator.java  // 입력 검증
```


---
## 구현 기능 목록

- [ ] **구분자 처리**
    - [ ] 기본 구분자 쉼표(`,`) 와 콜론(`:`) 외에 커스텀 구분자 (`"//[구분자]\n"`) 를 통해 구분자 추출
- [ ] **입력값 검증**
  - [ ] 입력값이 Null 또는 빈 문자열인 경우 '0' 값 반환
  - [ ] 구분자가 아닌 값이나 음수가 포함되면 ``IllegalArgumentException`` 발생
- [ ] **숫자 추출 및 덧셈 계산**
  - [ ] 구분자를 통해 숫자를 분리한 뒤 덧셈값 반환