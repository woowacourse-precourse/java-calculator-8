# java-calculator-precourse

입력한 문자열에서 숫자를 추출하여 더하는 계산기를 구현한다.

## 구현할 기능 목록

### Model
- [ ] 쉼표(,) 또는 콜론(:)을 구분자로 분리한 각 숫자의 합을 반환한다.
- [ ] 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 커스텀 구분자를 지정할 수 있다.
- [ ] 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 종료한다.

### View
- [ ] 사용자가 입력하는 값은 `camp.nextstep.edu.missionutils.Console`의 `readLine()`을 활용한다.
- [ ] 덧셈 결과를 출력한다.

### Controller
- [ ] 프로그램 실행의 시작점은 `Application`의 `main()`이다.


## 폴더 구조
```
calculator/
├── Application.java # controller
├── view/ # view
│   ├── InputView.java
│   └── OutputView.java
└── domain/ # model
    ├── Constants.java
    ├── StringUtils.java
    ├── StringCalculator.java
    ├── Parser.java
    └── Validator.java
```