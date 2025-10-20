# java-calculator-precourse

### 문자열에서 숫자를 뽑아서 더하는 기능
- [x]  **쉼표(,) 또는 콜론(:)을 구분자로 사용하는 문자열을 처리하는 기능**
    - [x]  쉼표(,) 또는 콜론(:)을 사용하여 숫자를 분리
    - [x]  분리한 합을 계산하여 반환
- [x]  **커스텀 구분자 기능**
    - [x]  입력 문자열의 맨 앞부분에 `"//[구분자]\n"` 형식으로 커스텀 구분자를 지정
    - [x]  커스텀 구분자를 기준으로 숫자를 분리하여 합산
- [x]  최종 덧셈결과 출력
    - [x]  입력된 문자열을 처리한 결과를 콘솔에 출력
    - 예: `"1,2:3"`을 입력하면 `결과 : 6`을 출력

### 예외 처리

- [x]  양수가 아닐시
- [x]  숫자가 아닌 값
- [x]  커스텀 구분자가 비정상적으로 입력된 경우
- [x]  구분자가 연속으로 입력된 경우
- [x]  NULL 값이 들어온 경우

### 아키텍쳐/패키지
	•	calculator.config.AppConfig — 싱글톤 DI 조립
	•	calculator.controller.CalculatorController — 플로우 제어
	•	calculator.service.CalculatorService — 검증→파싱→계산 오케스트레이션
	•	calculator.validator.InputValidator / DefaultInputValidator — 형식(validation)
	•	parser.InputParser / DefaultInputParser, CustomDelimiterParser — 파싱(토큰 분해)
	•	calculator.model.StringCalculator — 도메인 계산(숫자 변환/음수 검사/합산)
	•	calculator.view.InputView / OutputView — 입출력
	•	calculator.error.ErrorMessages — 에러 메시지 상수 일원화
