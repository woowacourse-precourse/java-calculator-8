package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static calculator.global.ErrorMessage.*;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    @Test
    void 커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(NEGATIVE_INPUT_ERROR.getMessage())
        );
    }

    @Test
    void 다양한_커스텀_구분자_사용_성공() {
        String[] testCases = {
                "///\\n1/2:3,4",
                "//\\\\n1,2:3\\4",
                "//^\\n1,2:3^4",
                "//[\\n1,2:3[4",
                "//]\\n1,2:3]4",
                "//|\\n1,2:3|4",
                "//-\\n1,2:3-4"
        };

        for (int i=0; i<testCases.length; i++) {
            String testCase = testCases[i];
            int num = i+1;
            assertSimpleTest(() -> {
                System.out.println("테스트 케이스 " + num  + " = " + testCase);
                run(testCase);
                assertThat(output()).contains("결과 : 10");
            });
        }
    }

    @Test
    void 구분자로_2글자_이상_입력_실패() {
        String[] testCases = {
                "////\\n1/2:3,4",
                "//\\\\\\n1,2:3\\4",
                "//^^^\\n1,2:3^4",
                "//[[[\\n1,2:3[4",
                "//]]]]\\n1,2:3]4",
                "//|||||||\\n1,2:3|4",
                "//--\\n1,2:3-4"
        };

        for (int i=0; i<testCases.length; i++) {
            String testCase = testCases[i];
            int num = i+1;
            assertSimpleTest(() -> {
                System.out.println("테스트 케이스 " + num  + " = " + testCase);
                assertThatThrownBy(() -> runException(testCase))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(CUSTOM_DELIMITER_ERROR.getMessage());
            });
        }
    }

    @Test
    void 아무것도_입력하지_않으면_실패() {
        assertThatThrownBy(() -> runException("    "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(NONE_INPUT.getMessage());
    }


    @Test
    void 입력형식_지키지_않으면_실패() {

        String testCase = "//1/2:3,4"; // //는 입력했지만, '\n'을 입력하지 않음

        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException(testCase))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(INVALID_INPUT.getMessage());
        });
    }

    @Test
    void 숫자_아닌_값을_입력하면_실패() {
        String[] testCases = {
                "///\\n1/안녕:3,4",
                "//\\\\n1,2:하세요\\4",
                "//^\\n1,이진원:3^4",
                "//[\\n1,2:입니다.[4",
                "//]\\n1,반가워요:3]4",
                "//|\\n1,2:3프리코스|4",
                "//-\\n1,화이팅:3-4"
        };


        for (int i=0; i<testCases.length; i++) {
            String testCase = testCases[i];
            int num = i+1;
            assertSimpleTest(() -> {
                System.out.println("테스트 케이스 " + num  + " = " + testCase);
                assertThatThrownBy(() -> runException(testCase))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(NOT_NUMBER_ERROR.getMessage());
            });
        }
    }

    @Test
    void 오버플로우_예외_추가() {
        long maxValue = Long.MAX_VALUE;

        String[] testCases = {
                maxValue + ",1",
                maxValue + "1,1"
        };

        for (int i=0; i<testCases.length; i++) {
            String testCase = testCases[i];
            int num = i+1;
            assertSimpleTest(() -> {
                System.out.println("테스트 케이스 " + num  + " = " + testCase);
                assertThatThrownBy(() -> runException(testCase))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage(OVERR_FLOW_ERROR.getMessage());
            });
        }
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
