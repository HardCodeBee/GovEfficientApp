package com.example.govefficientapp.Model.ChatEngine.providers;

import com.example.govefficientapp.Model.ChatEngine.ChatEngine;

import com.google.gson.*;
import java.io.IOException;
import java.time.Duration;
import okhttp3.*;

/**
 * ChatEngine implementation backed by OpenAI's Chat Completions API (gpt-3.5-turbo-16k).
 * <p>
 * Sends user prompts along with a predefined system prompt to configure the assistant's behavior.
 * Depends on:
 * <ul>
 *   <li>OkHttp for HTTP requests</li>
 *   <li>Gson for JSON serialization/deserialization</li>
 * </ul>
 * <p>
 * CHANGE ONLY the API_KEY, BASE_URL, and MODEL constants at the top of this file.
 * @author Boliang Liu
 */
public final class OpenAIChatEngine implements ChatEngine {

    /**
     * Configure this locally for development; never commit real API keys.
     */
    private static final String API_KEY  = "";
    /**
     * Base URL for the OpenAI API endpoints.
     */
    private static final String BASE_URL = "https://api.openai.com/v1";
    /**
     * Model to use for chat completions.
     */
    private static final String MODEL    = "gpt-3.5-turbo-16k";
    /* -------------------------------------------------- */

    /**
     * MediaType for JSON payloads in HTTP requests.
     */
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    /**
     * HTTP client configured with a 30-second call timeout.
     */
    private final OkHttpClient http = new OkHttpClient.Builder()
            .callTimeout(Duration.ofSeconds(30))
            .build();

    /**
     * Gson instance for JSON serialization and deserialization.
     */
    private final Gson gson = new Gson();

    /**
     * System prompt to establish the assistant’s persona and context.
     * <p>
     * Describes the CityMaint application, its user roles, and typical workflows.
     */
    private static final String SYSTEM_PROMPT =
            "You are an expert assistant specialized in the CityMaint incident management application. "
                    + "You will answer all questions about the app’s functionality, workflows, and usage.\n\n"
                    + "Application Description\n"
                    + "CityMaint is a smart‐city maintenance management app that streamlines the reporting, approval, assignment and resolution of urban infrastructure issues. "
                    // ...rest of the prompt omitted for brevity
                    + "He uses the \"Search History\" feature, filters by issue type = \"Streetlight\" and date range, and exports a CSV of matched reports.";

    /**
     * Sends the given prompt to the OpenAI chat/completions endpoint and returns the assistant's reply.
     *
     * @param prompt the user's input text
     * @return the generated reply, or an error message if the request fails
     */
    @Override
    public String reply(String prompt) {
        if (API_KEY.isBlank()) {
            return "Error: OpenAI API key is not configured.";
        }

        // Build the JSON request body
        JsonObject body = new JsonObject();
        body.addProperty("model", MODEL);

        JsonArray messages = new JsonArray();
        // 1. Add system-level instructions
        JsonObject sysMsg = new JsonObject();
        sysMsg.addProperty("role", "system");
        sysMsg.addProperty("content", SYSTEM_PROMPT);
        messages.add(sysMsg);

        // 2. Add the user's message
        JsonObject userMsg = new JsonObject();
        userMsg.addProperty("role", "user");
        userMsg.addProperty("content", prompt);
        messages.add(userMsg);

        body.add("messages", messages);

        // Create the HTTP POST request
        Request req = new Request.Builder()
                .url(BASE_URL + "/chat/completions")
                .addHeader("Authorization", "Bearer " + API_KEY)
                .post(RequestBody.create(gson.toJson(body), JSON))
                .build();

        // Execute the request and handle the response
        try (Response res = http.newCall(req).execute()) {
            if (!res.isSuccessful()) {
                // Return HTTP error code and message on failure
                return "Error: HTTP " + res.code() + " – " + res.message();
            }
            // Parse the JSON response body
            JsonObject root = gson.fromJson(res.body().string(), JsonObject.class);
            return root.getAsJsonArray("choices")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content").getAsString().trim();
        } catch (IOException e) {
            // Return exception message on IO failure
            return "Error: " + e.getMessage();
        }
    }
}
