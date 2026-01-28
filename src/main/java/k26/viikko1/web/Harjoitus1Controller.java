package k26.viikko1.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class Harjoitus1Controller {

    @RequestMapping("/*")
    public String showMessage() {
        return "This is the main page";
    }

    @RequestMapping("/contact")
    public String showContactInfo() {
        return "This is the contact page";
    }
    // location and name are parameters
    @RequestMapping("/hello2")
    public String sayHello(@RequestParam (required = false, defaultValue = "Moon") String location, @RequestParam String name) {
        return "Welcome to " + location + " " + name;
    }

}
