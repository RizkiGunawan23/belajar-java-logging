package rizki.gunawan.logging;

import org.junit.jupiter.api.Test;

public class MyTest {
    @Test
    void testRequestId() {
        MyController myController = new MyController(new MyService(new MyRepository()));
        myController.postSomething();
    }
}
