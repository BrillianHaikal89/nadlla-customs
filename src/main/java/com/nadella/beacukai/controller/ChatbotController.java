package com.nadella.beacukai.controller;

import com.nadella.beacukai.service.ChatbotService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/chatbot")
public class ChatbotController {
    
    private final ChatbotService chatbotService;
    
    public ChatbotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }
    
    @GetMapping
    public String chatbotPage() {
        return "index";
    }
    
    @PostMapping("/tanya")
    public String askQuestion(
            @RequestParam("pertanyaan") String pertanyaan,
            Model model) {
        
        String jawaban = chatbotService.getAnswer(pertanyaan);
        
        model.addAttribute("pertanyaan", pertanyaan);
        model.addAttribute("jawaban", jawaban);
        
        return "index";
    }
}