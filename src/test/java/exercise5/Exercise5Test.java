package exercise5;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class Exercise5Test {
    Map<String, Integer> values = new HashMap<>();

    @Test
    public void MapsContainKey() {

        values.put("2348932489237492", 1);
        values.put("239048320oru95", 2);

        assertThat(values).containsKey("239048320oru95");
    }

}
