# java-calculator-precourse
## 요구사항
### 기능 요구사항
- [X] 입력
> 하나의 문자열을 입력받음 (camp.nextstep.edu.missionutils.Console의 readLine())

- [ ] 출력 
> 결과를 출력함 (결과 : " ")

- [ ] 에러처리
  - [ ] 빈 문자열일 때
  - [ ] 구분자만 있고 숫자가 없을 때
  - [ ] 음수의 입력을 받았을 때
> 잘못된 값을 입력시 'IllegalArgumentException' 발생

- [ ] 구분자
  - [ ] 기존 구분자
  - [ ] 커스텀 구분자
> 기본 구분자는 ','와 ':'이며, 
> 커스텀 구분자는 문자열의 앞부분에 "//"와 "\n"사이의 문자열을 구분자로 사용함

- [ ] 덧셈
> 구분자로 나눈 문자열을 숫자의 덧셈처럼 더함


#### 입출력 요구 사항
```text
입력 : 구분자와 양수로 구성된 문자열
출력 : 덧셈 결과
결과 : 6
```

#### 실행 결과 예시
```terminaloutput
덧셈할 문자열을 입력해 주세요.
1,2:3
결과 : 6
```

### 프로그래밍 요구 사항
1. JDK 21 버전에서 실행 가능해야 한다.
2. 프로그램 실행의 시작점은 Application의 main()이다.
3. build.gradle 파일은 변경할 수 없으며, 제공된 라이브러리 이외의 외부 라이브러리는 사용하지 않는다.
4. 프로그램 종료 시 System.exit()를 호출하지 않는다.
5. 프로그래밍 요구 사항에서 달리 명시하지 않는 한 파일, 패키지 등의 이름을 바꾸거나 이동하지 않는다.
6. 자바 코드 컨벤션을 지키면서 프로그래밍한다.
7. 기본적으로 Java Style Guide를 원칙으로 한다.
#### 8. 라이브러리
camp.nextstep.edu.missionutils에서 제공하는 Console API를 사용하여 구현해야 한다.
사용자가 입력하는 값은 camp.nextstep.edu.missionutils.Console의 readLine()을 활용한다.