package tp1;

import org.junit.jupiter.api.Test;

public class CustomTests extends Tests {
    public CustomTests() {
        super("custom");
    }

    @Test
    public void test00() {
        testN(0);
    }
}
