# java-calculator-precourse
## 기능 목록

- 계산기 작업 관리자 기능 : CalculatorManager - start()
- 문자열 입력 멘트 출력 기능 : InputStartWriter - write()
- 문자열을 입력 받는 기능 : InputReader - read()
- 문자열을 분해 및 해석 : StringParser - parse()
- 커스텀 구분자를 추출하는 기능(문자열 앞부분에 `// \n`이 있는지 확인) : CustomDelimiterExtractor - extract()
    - 있다면 사이에 있는 문자열을 검증해야됨 : CustomDelimiterValidator - validate()
        - 빈문자열인지 확인하는 기능 (`//\n` 이거나 `// \n` 이면 계산 안됨) : isEmpty()
        - 구분자가 숫자를 포함하는지 판단하는 기능 : containsNumber()
        - 구분자인 콜론이나 쉼표와 같은지 확인하는 기능 : isAlreadyRegistered()
    - 모든 조건을 충족하면 커스텀 구분자를 구분자에 추가 : extract()
- 문자열에서 숫자를 꺼내는 기능 : NumberExtractor
    - 구분자로 구분되는 문자열 추출하는 기능 : extract()
    - 추출한 문자열이 적합한지 확인하는 기능 : NumberValidator - validate()
        - 문자열이 숫자로 이루어져 있는지 : isNumber()
        - 문자열이 음수가 아닌지 : isPositive()
- 문자열의 값을 계산하는 계산기 : Calculator - calculate()
- 결과를 출력하는 기능 - OutputWriter - write()