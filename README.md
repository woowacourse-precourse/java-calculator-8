# java-calculator-precourse

문자열 덧셈 계산기 (String Calculator)
이 프로젝트는 문자열로 주어진 숫자들을 구분자(Delimiter)에 따라 더하는 콘솔 기반 계산기 프로그램입니다.
모듈 설계는 기능별로 분리되어 있으며, AngularJS 커밋 컨벤션을 기준으로 단계별로 구현되었습니다.

기능 구현 단계
단계	파일명	커밋 메시지	주요 내용	의존 대상
1	DelimiterSet.java	feat: add DelimiterSet for delimiter regex generation	기본 구분자(, :)와 사용자 정의 구분자를 처리하기 위한 정규식 생성	없음
2	NumberTokens.java	feat: implement NumberTokens for parsing and summing number tokens	문자열 배열에서 각 숫자를 검증하고 합산하는 기능 구현	없음
3	InputParser.java	feat: create InputParser to extract custom delimiter and input body	입력에서 커스텀 구분자 선언(//;\n)과 본문(1;2;3)을 분리	없음
4	StringCalculator.java	feat: integrate overall string addition logic in StringCalculator	입력 파싱, 구분자 생성, 숫자 합산 기능을 통합	DelimiterSet, InputParser, NumberTokens
5	Application.java	feat: setup Application entry point with console input and result output	사용자 입력을 받아 StringCalculator에 전달하고 결과를 출력	StringCalculator
6	ApplicationTest.java	test: add unit tests for Application main logic	콘솔 입출력 및 계산 결과를 검증하는 단위 테스트 추가	Application
사용 예시
bash
입력: //;\n1;2;3
출력: 결과: 6
기본 구분자 사용 시:

text
입력: 1,2:3
출력: 결과: 6
커스텀 구분자 사용 시:

text
입력: //;\n4;5;6
출력: 결과: 15
클래스별 역할 요약
클래스	역할
DelimiterSet	문자열 구분에 사용될 정규식을 생성 ([,:;] 등)
NumberTokens	문자열을 파싱하고 양수 숫자로 검증 후 합산
InputParser	커스텀 구분자 선언부와 본문을 분리 (//;\n1;2;3)
StringCalculator	덧셈 계산의 전체 로직 제어
Application	프로그램 실행과 콘솔 입출력 담당
ApplicationTest	전체 기능 단위 테스트