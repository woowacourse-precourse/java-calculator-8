# 미션 - 문자열 덧셈 계산기

---
## 요구 사항

### 1. 과제 진행 요구 사항
* 미션 저장소를 **포크**하고 **클론**하는 것으로 시작한다.
* 기능을 구현하기 전 **README.md에 구현할 기능 목록을 정리해 추가**한다.
* Git의 커밋 단위는 앞 단계에서 정리한 기능 목록 단위로 추가하며, **AngularJS Git Commit Message Conventions**을 참고해 커밋 메시지를 작성한다.

### 2. 기능 요구 사항
* **기능 목표**
  * 입력한 문자열에서 숫자 및 다양한 구분자를 추출하여 더하는 계산기를 구현한다.
* **세부 사항**
  * 입력받은 문자열을 기본적으로 쉼표(`,`)와 콜론(`:`)을 기준으로 분리한다.
  * 문자열 입력으로 커스텀 구분자를 지정할 수 있다. 커스텀 구분자는 문자열 앞부분의 `//`와
    `\n` 사이에 위치하는 문자를 커스텀 구분자로 사용한다.
* **예외 처리**
  * 사용자가 잘못된 값(예: 음수)을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 애플리케이션이 종료되어야 한다.
* **입출력 요구 사항**
  * **입력:** 구분자와 양수로 구성된 문자열
  * **출력:** 덧셈 결과
  * **실행 결과 예시**
    ```
    덧셈할 문자열을 입력해 주세요.
    1,2:3
    결과 : 6
    ```

### 3. 프로그래밍 요구 사항
* JDK 21 버전에서 실행 가능해야 한다.
* 프로그램 실행의 시작점은 `Application`의 `main()`이다.
* `build.gradle`파일은 변경할 수 없으며, 제공된 라이브러리 이외의 외부 라이브러리는 사용하지 않는다.
* 프로그램 종료 시 `System.exit()`을 호출하지 않는다.
* Google Java Style Guide를 원칙으로 프로그래밍 한다.
* `camp.nextstep.edu.missionutils.Console`의 `readLine()`을 사용하여 사용자 입력을 받는다.

---
## 구현할 기능 목록

캡슐화를 최대한 지키며 클래스 구성을 책임에 맞춰 나눴고 SRP를 최대한 지켜 각각의 기능을 해당 책임에 맞는 클래스에 맞춰 분배했습니다.
* **실행 흐름제어**: RunCalculator

* **유의미한 값을 저장**
  * InputDTO
    * getInput 메소드
  * StringsDTO
    * 생성자: 내부 메소드들을 이용해 입력받은 문자열 배열의 유효성 검사를 실시하고 저장
    * checkValid 메소드
    * checkNegative 메소드

* **IO 관련 로직**: IOConsle
  * readInput 메소드
  * printResult 메소드

* **문자열 분석**: StringParser
  * parse 메소드: 입력으로 들어온 문자열을 구분자로 나눠서 리턴
  * containsCustomDelimiter 메소드
  * getCombineDelimiter 메소드

* **계산**: Numbers
  * 생성자: 문자열 배열을 숫자열 배열로 변환해서 저장
  * getSum 메소드

---
## 테스트 실행 가이드

미션 제출 전, 구현한 기능이 요구 사항을 모두 만족하는지 다음 명령어로 확인한다.

1. **Java 버전 확인 (JDK 21):**
    ```terminal
    java -version
    ```
2.  **테스트 실행:**
    * Mac 또는 Linux:
        ```bash
        ./gradlew clean test
        ```
    * Windows:
        ```bash
        gradlew.bat clean test  //또는
        .\gradlew.bat clean test
        ```

모든 테스트 통과 시 다음과 같은 메시지가 출력됩니다.
```
BUILD SUCCESSFUL in 0s
```