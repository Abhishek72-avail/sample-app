package com.sample_app.sample_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleRestControllerExample {

    @GetMapping("/hello")
    public String hello()
    {
        return "🚀 Hello DevOps Learner! 🚀\n\n" +
               "Welcome to Day 28 of your amazing DevOps journey!\n\n" +
               "You've been learning, growing, and building for 28 days straight. " +
               "That's dedication, persistence, and passion for technology!\n\n" +
               "🇮🇳 Happy 79th Independence Day! 🇮🇳\n" +
               "Just like our nation's journey to independence, your journey in DevOps " +
               "is about freedom - freedom to deploy, scale, and innovate!\n\n" +
               "Keep coding, keep learning, keep growing! 💪";
    }

    @GetMapping("/greet")
    public String greet()
    {
        return "🌟 Greetings, DevOps Champion! 🌟\n\n" +
               "Day 28 Achievement Unlocked! 🏆\n\n" +
               "You're building the future with:\n" +
               "🐳 Docker containers\n" +
               "☸️ Kubernetes orchestration\n" +
               "🔧 CI/CD pipelines\n" +
               "☁️ Cloud technologies\n\n" +
               "🇮🇳 On this Independence Day, remember: 🇮🇳\n" +
               "Technology gives us freedom to innovate and create!\n\n" +
               "Spring Boot + DevOps = Powerful Applications! 🚀\n" +
               "Jai Hind! Keep building amazing things! 💻";
    }

    @GetMapping("/devops-motivation")
    public String devopsMotivation()
    {
        return "💪 DevOps Day 28 - Motivation Boost! 💪\n\n" +
               "🎯 Remember Why You Started:\n" +
               "• To build better software\n" +
               "• To automate repetitive tasks\n" +
               "• To deploy with confidence\n" +
               "• To scale applications globally\n\n" +
               "🌟 What You've Learned So Far:\n" +
               "• Containerization with Docker\n" +
               "• Infrastructure as Code\n" +
               "• Continuous Integration/Deployment\n" +
               "• Monitoring and Logging\n" +
               "• Cloud-native development\n\n" +
               "🚀 Keep Going Because:\n" +
               "Every expert was once a beginner!\n" +
               "Every deployment teaches you something new!\n" +
               "Every bug makes you a better developer!\n\n" +
               "🇮🇳 Happy Independence Day! 🇮🇳\n" +
               "Your DevOps skills are your independence in the tech world!";
    }

    @GetMapping("/independence-tech")
    public String independenceTech()
    {
        return "🇮🇳 Tech Independence Day Special! 🇮🇳\n\n" +
               "79 Years of Independence + Day 28 of DevOps = Perfect Combination!\n\n" +
               "🏛️ From Freedom Fighters to Code Fighters:\n" +
               "Our ancestors fought for political independence,\n" +
               "We fight for technological excellence!\n\n" +
               "🚀 DevOps is Our Digital Independence:\n" +
               "• Freedom from manual deployments\n" +
               "• Freedom from environment inconsistencies\n" +
               "• Freedom from slow release cycles\n" +
               "• Freedom to innovate and scale\n\n" +
               "💻 Building Digital India, One Container at a Time!\n\n" +
               "Jai Hind! Vande Mataram! 🙏\n" +
               "Keep coding for a better tomorrow! 🌟";
    }
}
