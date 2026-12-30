package exercise1;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class Exercise1Test {

    private int value1 = 2;
    private int value2 = 2;
    private int value3 = 3;
    private int value4 = 5;

    public int getValue2() {
        return value2;
    }

    public int getValue1() {
        return value1;
    }

    public int getValue3() {
        return value3;
    }

    public int getValue4() {
        return value4;
    }

    @Test
    public void TwoIntegersisEqual() {

        assertThat(value1).isEqualTo(value2);

    }

    public void TwoIntegerNotEqual() {

        assertThat(value3).isNotEqualTo(value4);

    }
}
