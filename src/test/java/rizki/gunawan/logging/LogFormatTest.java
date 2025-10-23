package rizki.gunawan.logging;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogFormatTest {

    private static final Logger log = LoggerFactory.getLogger(LogFormatTest.class);

    @Test
    void testLogFormat() {
        log.info("Without Parameter");
        int a = 10;
        int b = 10;
        int c = a + b;
        log.info("{} + {} = {}", a, b, c);
        log.error("Error Fatal", new NullPointerException());
    }
}
