package rizki.gunawan.logging;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

public class MyController {
    
    private static final Logger log = LoggerFactory.getLogger(MyController.class);

    private MyService myService;

    public MyController(MyService myService) {
        this.myService = myService;
    }

    public void postSomething() {
        String requestId = UUID.randomUUID().toString();
        MDC.put("requestId", requestId);
        log.info("Controller postSomething");
        myService.createSomething();
        MDC.remove("requestId");
    }

}
