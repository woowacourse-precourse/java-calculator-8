# java-calculator-precourse

## 구현할 기능 목록

### 문자열 입/출력  기능
- [x] **main**: 문자열을 입력받습니다.
- [x] **main**: 문자열을 출력합니다.

### 구분자 유틸
- [x] **getInputDelimiterRegex**: 입력값에서 커스텀 구분자 존재 여부 확인 후 사용될 모든 구분자 regex를 제공해 주는 기능
- [x] **getDelimiterRegistrationRemovedInput**: 커스텀 구분자 등록 폼 "//\n"을 제거한 입력값을 제공해 주는 기능
- [x] **validateDelimiterRegisterForm**: 커스텀 구분자 등록 폼이 유요한지 확인해주는 기능
- [x] **validateCustomDelimiter**: 커스텀 구분자가 유요한 형태인지 확인해주는 기능

### 입력값 파싱 유틸
- [x] **splitNumbers**: 입력값을 구분자를 이용하여 여러개의 정수로 나눠주는 기능
- [x] **validateNumbers**: 나눠진 여러개의 정수가 유요한 값인지 확인해주는 기능

### 계산 유틸
- [x] **sum**: 입력받은 여러 정수의 합을 구해주는 기능
