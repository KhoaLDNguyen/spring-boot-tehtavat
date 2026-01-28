package k26.viikko1.web;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import k26.viikko1.domain.Friend;

@Controller
public class FriendController {

    private final List<Friend> friends = new ArrayList<>();

    public FriendController() {
        // esimerkkidata kuten kuvassa
        friends.add(new Friend("Minna", "Minnanen"));
        friends.add(new Friend("Tanja", "Tanjanen"));
        friends.add(new Friend("Jukka", "Jukkanen"));
    }

    @RequestMapping("/friends")
    public String listFriends(Model model) {
        model.addAttribute("friends", friends);
        return "friends";
    }

    @RequestMapping("/add")
    public String addFriendForm(Model model) {
        model.addAttribute("friend", new Friend());
        return "addfriend";
    }

    @PostMapping("/save")
    public String saveFriend(@ModelAttribute Friend friend) {
        friends.add(friend);
        return "redirect:/friends";
    }
}
