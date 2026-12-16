package com.robson.smartbudget.controller;
import com.robson.smartbudget.service.AssistantService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/assistant") public class AssistantController {
 private final AssistantService assistant;public AssistantController(AssistantService assistant){this.assistant=assistant;}
 public record Prompt(@NotBlank String message){}
 @PostMapping("/chat") public Map<String,String> chat(@Valid @RequestBody Prompt prompt){return Map.of("response",assistant.ask(prompt.message()));}
}
