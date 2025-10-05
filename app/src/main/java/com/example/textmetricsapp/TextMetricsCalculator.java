package com.example.textmetricsapp;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextMetricsCalculator {

    public int countSentences(String text) {
        String[] sentences = text.split("[.!?]+");
        int count = 0;
        for (String sentence : sentences) {
            if (!sentence.trim().isEmpty()) count++;
        }
        return count;
    }

    public int countWords(String text) {
        String[] words = text.trim().split("\\s+");
        return words.length;
    }

    public int countPunctuation(String text) {
        Pattern pattern = Pattern.compile("[., ]");
        Matcher matcher = pattern.matcher(text);
        int count = 0;
        while (matcher.find()) count++;
        return count;
    }

    public int countNumbers(String text) {
        int count = 0;
        for (char c : text.toCharArray()) {
            if (Character.isDigit(c)) count++;
        }
        return count;
    }
}
