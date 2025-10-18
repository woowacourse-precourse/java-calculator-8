# java-calculator-precourse

## StringCalculator 클래스 초기 설정
- [x] StringCalculator 생성
- [x] TestStringCalculator 생성

## 1차 test 케이스 작성
- [x] 빈 문자열 입력 시
- [x] 음수 입력 시
- [x] 숫자가 아닌 값 입력 시 
- [x] 숫자 하나 입력 시
- [x] 쉼표 구분자 덧셈 시
- [x] 콜론 구분자 덧셈 시
- [x] 쉼표 콜론 구분자 덧셈 시
- [x] 커스텀 구분자 덧셈 시

## 기능 구현
### 입력
  - [x] `basic inpurt`: 기본 입력
### 파싱
  - [x] `parsing by delimiters "," and ":"`: 기본 구분자 파싱
  - [x] `parsing by custom delimiters`: 커스텀 구분자 파싱
  - [ ] `string add`: 문자열 덧셈 기능
### 예외처리
  - __기능 구현 시 추가 필요한 테스트 들__
  - [ ] `basic exception`: 기본 예외 처리

## 고민거리
- 커스텀 구분자가 입력된 경우의 구분자는
  - 기존구분자 + 커스텀 구분자 둘다 구분자로
  - 커스텀 구분자만!
- 커스텀 구분자에 문자열이 들어온 경우? (ex: `abc`)
  - `abc` 을 구분자로 두기 vs `a`, `b`, `c` 따로 구분자로 두기
  - 그냥 예외처리하기로 -> `커스텀 구분자는 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자를 커스텀 구분자로 사용한다.`
- 
