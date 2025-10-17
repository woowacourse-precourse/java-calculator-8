# 프리코스 1주차 과제 계획서

## 구현할 기능 목록
### 입력 받기
- #### 사용자의 입력을 받아 문자열로 저장하는 기능
### 입력을 검증하고 처리하기
- #### 입력받은 문자열을 처리해 결과를 만들어 내는 흐름을 맡는 기능
- #### 입력받은 문자열이 공백 또는 null 인지 검증하는 기능
- #### 입력받은 문자열을 구분자 지정 부분과 숫자 문자열로 구분하는 기능
- #### 입력받은 문자열을 유효한 구분자들로 분리하는 기능
- #### 문자열 배열에서 수를 추출하는 기능
- #### 추출하려는 수가 양의 정수인지 검증하는 기능
- #### 추출한 수를 합해 결과를 계산하는 기능
### 결과를 출력하는 기능
- #### 결과를 포함하는 결과 문자열을 출력하는 기능

## 유념할 내용

### 기능 요구 사항
- 쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 입력받는 경우 구분자를 기준으로 숫자를 분리 해 각 숫자의 합을 반환한다.
- 기본 구분자 외에 커스텀 구분자를 지정할 수 있어야 한다. 입력 된 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자를 구분자로 설정한다.
- 사용자의 잘못된 입력 값에 대해서 ```IllegalArgumentException```을 발생시킨 다음 애플리케이션을 종료한다.

#### 실행 결과 예시
```
덧셈할 문자열을 입력해 주세요.
1,2,:3
결과 : 6
```

### 과제 진행 요구 사항
- 지정된 저장소를 포크하고 클론하는 것으로 시작한다.
- 기능을 구현하기 전, README.md 에 구현할 기능 목록을 정리해 추가한다.
- Git의 커밋 단위는 위의 구현할 기능 단위로 추가한다.
- 커밋 메세지는 [AngularJS Git Commit Message Conventions](https://gist.github.com/stephenparish/9941e89d80e2bc58a153)를 참고한다.

### 커밋 메세지 형식
#### type 의 구분
- **feat**: 기능 추가
- **fix**: 버그 수정
- **docs**: 문서 수정
- **style**: 코드의 스타일(코드 내용 수정x) ex) 들여쓰기, 세미콜론 등..
- **refactor**: 코드 리팩토링
- **test**: 테스트 코드 수정 및 추가
- **chore**: 패키지 설정 등 프로덕션 코드와 무관한 부분의 수정


    <type>(<scope>): <subject>
    <BLANK LINE>
    <body>
    <BLANK LINE>
    <footer>

    ***예시***

    feat($browser): onUrlChange event (popstate/hashchange/polling)

    Added new event to $browser:
    - forward popstate event if available
    - forward hashchange event if popstate not available
    - do polling when neither popstate nor hashchange available

    Breaks $browser.onHashChange, which was removed (use onUrlChange instead)

### 프로그래밍 요구 사항
