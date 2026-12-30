package exercise6;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class Exercise6Test {

    @Test
    public void throwsArrayException() {
        Exercise6 array = new Exercise6();
        boolean error = false;
        try {
            array.accessWrongPosition();
        } catch (ArrayIndexOutOfBoundsException e) {
            error = true;
        }
        assertThat(error).isTrue();
    }
}