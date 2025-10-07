//package com.language.translator.service;
//
//import com.google.cloud.translate.Translate;
//import com.google.cloud.translate.TranslateOptions;
//import com.google.cloud.translate.Translation;
//
//public class LanguageTranslator {
//	 
//	public static void main(String[] args) {
//		Translate translate = TranslateOptions.getDefaultInstance().getService();
//
//	     // Text to translate
//	     String textToTranslate = "Hello, how are you today?";
//
//	     // Source language (optional, can be auto-detected)
//	     String sourceLanguage = "en";
//
//	     // Target language
//	     String targetLanguage = "es"; // Spanish
//
//	     // Perform translation
//	     Translation translation = translate.translate(
//	         textToTranslate,
//	         Translate.TranslateOption.sourceLanguage(sourceLanguage),
//	         Translate.TranslateOption.targetLanguage(targetLanguage)
//	     );
//
//	     // Output the result
//	     System.out.println("Original: " + textToTranslate);
//	     System.out.println("Translated: " + translation.getTranslatedText());
//	}
//
//}
