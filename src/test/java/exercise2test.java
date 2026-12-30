import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


public class exercise2test {

    Object a = new Object();
    Object b = a;
    Object c = new Object();

    @Test
    public void TwoObjectsisSame(){
        assertThat(a).isSameAs(b);
    }

    @Test
    public void TwoObjectsisDiferent(){
        assertThat(a).isNotSameAs(c);
    }

}
