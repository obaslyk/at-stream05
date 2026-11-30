package example;

import org.assertj.core.api.Assertions;
import java.util.List;

public class TestMainExample4 {


    public void checkAssertions(int digit, List<Integer> fibList) {
        Assertions.assertThat(digit)
                .isNotZero();

    }
}



