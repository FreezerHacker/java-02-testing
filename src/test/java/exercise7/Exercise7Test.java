package exercise7;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class Exercise7Test {

    @Test
    public void optionalIsEmpty() {

        Optional<String> empty = Optional.empty();

        assertThat(empty).isEmpty();

    }
}