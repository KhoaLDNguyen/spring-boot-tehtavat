package k26.viikko1.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Viikko1Controller {

  
    @RequestMapping("/sayHello")
    public String returnGreeting(
            @RequestParam(name = "nimesi", required = false, defaultValue = "Kalle") String etunimi) {
        return "Hello World! Tervehdys " + etunimi;
    }

    @RequestMapping("/sayHello2")
    public String returnGreeting2(@RequestParam String etunimi) {
        return "Hello World! Tervehdys " + etunimi;
    }

    @RequestMapping("/sayHelloAndAge")
    public String returnGreeting3(
            @RequestParam(name = "nimesi", required = false, defaultValue = "Kalle") String etunimi,
            @RequestParam int ika) {
        return "Hello World! Tervehdys " + etunimi + ", " + ika + " vuotta vanha.";
    }
}
