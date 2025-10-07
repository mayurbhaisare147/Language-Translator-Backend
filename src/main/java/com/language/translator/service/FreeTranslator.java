//package com.language.translator.service;
//
//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.io.OutputStream;
//import java.io.StringReader;
//import java.net.HttpURLConnection;
//import java.net.URL;
//
//import com.google.gson.JsonObject;
//import com.google.gson.JsonParser;
//import com.google.gson.JsonSyntaxException;
//import com.google.gson.stream.JsonReader;
//
//public class FreeTranslator {
//
//	private static final String API_URL = "https://libretranslate.de/translate";
////	private static final String API_URL = "https://translate.argosopentech.com/translate";
//
//	public static String translate(String text, String sourceLang, String targetLang) {
//		try {
//			URL url = new URL(API_URL);
//			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//			conn.setRequestMethod("POST");
//			conn.setRequestProperty("Content-Type", "application/json; utf-8");
//			conn.setRequestProperty("Accept", "application/json");
//			conn.setDoOutput(true);
//
//			// Create JSON body
//			String jsonInputString = String.format("{\"q\":\"%s\",\"source\":\"%s\",\"target\":\"%s\"}", text,
//					sourceLang, targetLang);
//
//			// Send request
//			try (OutputStream os = conn.getOutputStream()) {
//				byte[] input = jsonInputString.getBytes("utf-8");
//				os.write(input, 0, input.length);
//			}
//
//			// Read response
//			StringBuilder response = new StringBuilder();
//			try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"))) {
//				String line;
//				while ((line = br.readLine()) != null) {
//					response.append(line);
//				}
//			}
//
//			String jsonResponse = response.toString();
//
//			// 🔍 PRINT RAW RESPONSE TO DEBUG
//			System.out.println("Raw API Response: " + jsonResponse);
//
//			// Use lenient parser to accept malformed input
//			JsonReader jsonReader = new JsonReader(new StringReader(jsonResponse));
//			jsonReader.setLenient(true); // Allow malformed JSON
//
//			JsonObject jsonObject = JsonParser.parseReader(jsonReader).getAsJsonObject();
//			return jsonObject.get("translatedText").getAsString();
//
//		} catch (IOException e) {
//			System.err.println("HTTP Error: " + e.getMessage());
//			e.printStackTrace();
//		} catch (JsonSyntaxException e) {
//			System.err.println("Invalid JSON received. Possible causes:");
//			System.err.println("- API is down");
//			System.err.println("- Rate limited (too many requests)");
//			System.err.println("- Using public instance without delay");
//			e.printStackTrace();
//		}
//		return null;
//	}
//
//	public static void main(String[] args) {
//		String result = translate("Hello, how are you?", "en", "es");
//		if (result != null) {
//			System.out.println("Translation: " + result);
//		} else {
//			System.out.println("Translation failed.");
//		}
//	}
//}