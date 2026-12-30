package exercise3;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class Exercise3Test {

    int [] arrayOne = {1,2,3,4,5,6,7};
    int [] arrayTwo = {1,2,3,4,5,6,7};



    @Test
    public void ArraySame() {
        assertThat(arrayOne).isEqualTo(arrayTwo);
    }

}
