package com.sample_app.sample_app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.ui.Model;

@Controller
public class IndependenceDayController {

    @GetMapping("/devops-page")
    public String devopsPage(Model model) {
        model.addAttribute("day", "28");
        model.addAttribute("message", "DevOps Learning Journey");
        return "devops-page";
    }

    @GetMapping("/day28-status")
    @ResponseBody
    public String day28Status() {
        return "🎉 DevOps Day 28 Status Report! 🎉\n\n" +
               "📊 Progress: 28/100 Days Complete\n" +
               "💪 Consistency: 28 Days Straight!\n" +
               "🧠 Skills Gained: Docker, K8s, CI/CD, Cloud\n" +
               "🚀 Motivation Level: Maximum!\n\n" +
               "🇮🇳 Independence Day Bonus: 🇮🇳\n" +
               "Your dedication to learning is your path to technological independence!\n\n" +
               "Keep going, DevOps warrior! 💻✨";
    }

    @GetMapping("/celebration")
    @ResponseBody
    public String celebration() {
        return "🎊 Double Celebration Time! 🎊\n\n" +
               "🏆 DevOps Day 28 Achievement Unlocked!\n" +
               "🇮🇳 79th Independence Day Celebration!\n\n" +
               "Two reasons to be proud today:\n" +
               "1. Your consistent learning journey\n" +
               "2. Our nation's freedom and progress\n\n" +
               "🌟 Message of the Day:\n" +
               "Just like India's journey to independence required persistence,\n" +
               "your DevOps mastery requires daily dedication!\n\n" +
               "Jai Hind! Keep Learning! 🚀🇮🇳";
    }
}
