package k26.viikko1.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import k26.viikko1.domain.Student;

@Controller
public class StudentController {

    @RequestMapping("/students")
    public String students(Model model) {
        List<Student> students = new ArrayList<>();
     students.add(new Student("Jermaine", "Cole"));
students.add(new Student("Anthony", "Brown"));
students.add(new Student("Bruno", "Mars"));


        model.addAttribute("students", students);
        return "students"; 
    }
}
