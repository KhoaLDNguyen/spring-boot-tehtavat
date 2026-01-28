package k26.viikko1.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloThymeleafController {

    @RequestMapping("/hello")
    public String hello(
            @RequestParam String name,
            @RequestParam int age,
            Model model) {

        model.addAttribute("name", name);
        model.addAttribute("age", age);
        return "hello";
    }
}
