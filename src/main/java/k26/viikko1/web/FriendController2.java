package k26.viikko1.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import k26.viikko1.domain.Friend;

@Controller
public class FriendController2 {

    private final List<Friend> friends = new ArrayList<>();

    public FriendController2() {
        friends.add(new Friend("Minna", "Minnanen"));
        friends.add(new Friend("Tanja", "Tanjanen"));
        friends.add(new Friend("Jukka", "Jukkanen"));
    }

    @GetMapping("/friends2")
    public String showPage(Model model) {
        model.addAttribute("friends", friends);
        model.addAttribute("friend", new Friend()); // lomaketta varten
        return "friends2";
    }

    @PostMapping("/friends2")
    public String addFriend(@ModelAttribute Friend friend) {
        friends.add(friend);
        return "redirect:/friends2";
    }
}
