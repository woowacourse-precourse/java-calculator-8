# java-calculator-precourse
25년 우테코 프리코스 (백엔드) 1주차 과제 - 문자열 덧셈 계산기 구현

---

## 사용한 기술
- Java 21
- JUnit 5
- Gradle

## 주요 기능 목록 정리
    1. 문자열을 입력 받는 기능 (View)
        - 문자열 최대 길이는 100으로 설정
    2. 입력 받은 문자열에서 숫자만 추출하는 기능 (Model)
        - ,와 :를 구분자로 분리
        - //와 \n 사이에 위치하는 문자를 커스텀 구분자로 설정
    3. 예외처리
        - 사용자가 값을 잘못 입력하면 IllegalArgumentException을 발생 후 종료 (Model, Conrtoller)
            - 양수만 입력 가능
        
## 프로젝트 구조
MVC 패턴을 기반으로 패키지를 분리

- Application.java : 프로그램의 시작점
- view : 사용자 입/출력 화면
- model : 덧셈 계산 로직 등 핵심 비즈니스 로직
- contoller : model과 view를 연결하고 실행 흐름 제어