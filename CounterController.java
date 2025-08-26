package Lektion_3;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // gör till en web controller
public class CounterController {

    @GetMapping("/counter")
    public Counter getCounter() {

        return new Counter(1, 41);
    }
}
