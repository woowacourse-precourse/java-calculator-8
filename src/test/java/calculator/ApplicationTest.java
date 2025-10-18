package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    //@Test
    //void 커스텀_구분자_사용() {
    //    assertSimpleTest(() -> {
    //        run("//;\\n1");
    //        assertThat(output()).contains("결과 : 1");
    //    });
    //}

    //@Test
    //void 커스텀_구분자_사용_1() {
    //    assertSimpleTest(() -> {
    //        run("//;a\\n1a1a");
    //        assertThat(output()).contains("결과 : 2");
    //    });
    //}
    //
    //@Test
    //void 커스텀_구분자_사용_2() {
    //    assertSimpleTest(() -> {
    //        run("//'a12;a\\n'a12;a1'a12;a1");
    //        assertThat(output()).contains("결과 : 2");
    //    });
    //}

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    //@Test
    //void 예외_테스트_1() {
    //    assertSimpleTest(() ->
    //            assertThatThrownBy(() -> runException("//\n1"))
    //                    .isInstanceOf(IllegalArgumentException.class)
    //    );
    //}

    //@Test
    //void 예외_테스트_2() {
    //    assertSimpleTest(() ->
    //            assertThatThrownBy(() -> runException("//\\n1"))
    //                    .isInstanceOf(IllegalArgumentException.class)
    //    );
    //}

    @Test
    void 제로(){
        assertSimpleTest(() -> {
            run("\n");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 구분자_앞(){
        assertSimpleTest(() -> {
            run(",1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    void 구분자_뒤(){
        assertSimpleTest(() -> {
            run("1:");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    void 쉼표(){
        assertSimpleTest(() -> {
            run("1,2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    void 콜론(){
        assertSimpleTest(() -> {
            run("10:20:30");
            assertThat(output()).contains("결과 : 60");
        });
    }

    @Test
    void 쉼표_콜론_1(){
        assertSimpleTest(() -> {
            run("10,20:30");
            assertThat(output()).contains("결과 : 60");
        });
    }

    @Test
    void 쉼표_콜론_2(){
        assertSimpleTest(() -> {
            run("300:20,10");
            assertThat(output()).contains("결과 : 330");
        });
    }

    @Test
    void 큰수(){
        assertSimpleTest(() -> {
            run("1234125123124123123124123:12312412512312,123124534563525234234235");
            assertThat(output()).contains("결과 : 1357249657699960769870670");
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
