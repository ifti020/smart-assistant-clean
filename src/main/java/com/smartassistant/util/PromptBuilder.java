package com.smartassistant.util;

public class PromptBuilder {

    public static String buildPrompt(String userMessage) {
        return """
        You are an AI assistant that converts natural language into structured JSON.
        Possible actions:
        1. CREATE_TODO → when user wants to schedule or remember something.

        Output format (strict JSON only):
        {
          "action": "CREATE_TODO",
          "title": "<short task title>",
          "datetime": "<ISO_LOCAL_DATE_TIME>"
        }

        User message: "%s"
        """.formatted(userMessage);
    }
}
