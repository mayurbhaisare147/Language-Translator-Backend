package com.language.translator.service;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

import org.springframework.stereotype.Service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

@Service
public class ReliableTranslator {

    public  String translate(String text, String sourceLang, String targetLang) {
        try {
            // Encode the text properly
            String encodedText = URLEncoder.encode(text, "UTF-8");
            String apiUrl = "https://api.mymemory.translated.net/get?q=" + encodedText +
                            "&langpair=" + sourceLang + "|" + targetLang;

            // Create connection
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Read response
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Print raw response for debugging
            System.out.println("Raw Response: " + response.toString());

            // Parse JSON
            JsonObject jsonResponse = JsonParser.parseString(response.toString()).getAsJsonObject();

            // Check for error
            if (jsonResponse.has("responseStatus") && jsonResponse.get("responseStatus").getAsInt() != 200) {
                System.err.println("Translation failed: " + jsonResponse.get("responseText").getAsString());
                return null;
            }

            // Extract translated text
            JsonObject responseData = jsonResponse.getAsJsonObject("responseData");
            if (responseData == null) return null;

            String translatedText = responseData.get("translatedText").getAsString();
            return java.net.URLDecoder.decode(translatedText, "UTF-8"); // Decode HTML entities

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

}