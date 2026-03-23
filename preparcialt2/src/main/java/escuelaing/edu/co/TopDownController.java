package escuelaing.edu.co;

import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController

public class TopDownController {
    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();
    @GetMapping("/topdown")
    public float topdown(@RequestParam(value = "n1") float n1, @RequestParam(value = "n2") float n2) {
    return (float) Math.floor(n1 + n2);
    }
}