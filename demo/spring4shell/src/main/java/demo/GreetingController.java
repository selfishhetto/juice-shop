package demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {
    // Data binding parametrov požiadavky do objektu (vzor, ktorého sa týka Spring4Shell)
    @PostMapping("/greeting")
    public String greeting(Greeting greeting) {
        return "Ahoj " + greeting.getName();
    }
}
