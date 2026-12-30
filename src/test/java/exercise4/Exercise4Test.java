package exercise4;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class Exercise4Test {

    List<Object> objects = new ArrayList<>();

    Dog dog = new Dog("Yorksay");
    Car car = new Car("Opel");
    String otherthing = "perro";
    Integer number = 1;
    Car othermodel = new Car("Labmorghini");


    @Test
    public void objectsInsertionOrder() {
        objects.add(dog);
        objects.add(car);
        objects.add(otherthing);
        objects.add(number);

        assertThat(objects).containsExactly(dog, car, otherthing, number);
    }

    @Test
    public void objectsInsertionDesorder() {
        objects.add(dog);
        objects.add(car);
        objects.add(otherthing);
        objects.add(number);

        assertThat(objects).containsExactlyInAnyOrder(dog, car, number, otherthing);
    }

    @Test
    public void objectsInsertionCheckOneTime() {
        objects.add(dog);
        objects.add(car);
        objects.add(otherthing);
        objects.add(number);

        assertThat(objects).containsOnlyOnce(car);
    }

    @Test
    public void notContainObject() {
        objects.add(dog);
        objects.add(car);
        objects.add(otherthing);
        objects.add(number);

        assertThat(objects).doesNotContain(othermodel);
    }

}
