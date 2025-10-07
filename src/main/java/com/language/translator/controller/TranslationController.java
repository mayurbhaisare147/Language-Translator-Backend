package com.language.translator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.language.translator.service.ReliableTranslator;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow all origins (for dev only)
public class TranslationController {
	
	@Autowired
	ReliableTranslator translator;

    // Reuse your translate method (we'll move it to a service)
    @GetMapping("/translate")
    public ResponseEntity<?> translateText(
            @RequestParam String text,
            @RequestParam(defaultValue = "auto") String source,
            @RequestParam String target) {

        // Validate input
        if (text == null || text.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("{\"error\": \"Text to translate is required\"}");
        }
        if (target == null || target.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("{\"error\": \"Target language code is required\"}");
        }

        // Perform translation
        String translated = translator.translate(text, source, target);

        if (translated != null) {
            return ResponseEntity.ok().body(
                "{ \"original\": \"" + text + "\", " +
                "\"translated\": \"" + translated + "\", " +
                "\"source\": \"" + source + "\", " +
                "\"target\": \"" + target + "\" }"
            );
        } else {
            return ResponseEntity.status(500).body(
                "{ \"error\": \"Translation failed. Check language codes or try again.\" }"
            );
        }
    }
}
