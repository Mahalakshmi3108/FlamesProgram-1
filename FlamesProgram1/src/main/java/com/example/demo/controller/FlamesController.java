package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FlamesController {

    @GetMapping("/")
    public String home() {
        return "index";
    
    }

    @PostMapping("/calculate")
    public String calculate(
            @RequestParam(value = "boyName", required = false) String boyName,
            @RequestParam(value = "girlName", required = false) String girlName,
            Model model) {

        if (boyName == null || girlName == null || boyName.isEmpty() || girlName.isEmpty()) {
            model.addAttribute("result", "Please enter both names");
            model.addAttribute("emoji", "⚠️");
            return "index";
        }

        String result = getFlamesResult(boyName, girlName);
        String emoji = getEmoji(result);

        model.addAttribute("result", result);
        model.addAttribute("emoji", emoji);

        return "index";
    }

    private String getFlamesResult(String n1, String n2) {

        n1 = n1.toLowerCase().replaceAll("\\s", "");
        n2 = n2.toLowerCase().replaceAll("\\s", "");

        StringBuilder sb1 = new StringBuilder(n1);
        StringBuilder sb2 = new StringBuilder(n2);

        for (int i = 0; i < sb1.length(); i++) {
            for (int j = 0; j < sb2.length(); j++) {
                if (sb1.charAt(i) == sb2.charAt(j)) {
                    sb1.deleteCharAt(i);
                    sb2.deleteCharAt(j);
                    i--;
                    break;
                }
            }
        }

        int count = sb1.length() + sb2.length();
        String flames = "FLAMES";

        while (flames.length() > 1) {
            int index = (count % flames.length()) - 1;
            flames = (index >= 0)
                    ? flames.substring(index + 1) + flames.substring(0, index)
                    : flames.substring(0, flames.length() - 1);
        }

        return switch (flames.charAt(0)) {
            case 'F' -> "Friends";
            case 'L' -> "Love";
            case 'A' -> "Affection";
            case 'M' -> "Marriage";
            case 'E' -> "Enemy";
            case 'S' -> "Siblings";
            default -> "Unknown";
        };
    }

    private String getEmoji(String result) {
        return switch (result) {
            case "Friends" -> "👫";
            case "Love" -> "❤️";
            case "Affection" -> "💕";
            case "Marriage" -> "💍";
            case "Enemy" -> "😠";
            case "Siblings" -> "👭";
            default -> "❓";
        };
    }
}
