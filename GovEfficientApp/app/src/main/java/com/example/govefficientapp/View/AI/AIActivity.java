package com.example.govefficientapp.View.AI;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.govefficientapp.Facade.AppFacade;
import com.example.govefficientapp.Model.ChatHistoryDAO.ChatResponse;
import com.example.govefficientapp.R;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Activity for the AI assistant interface using centralized AppFacade.
 */
public class AIActivity extends AppCompatActivity {

    /** Displays chat messages */
    private RecyclerView recyclerView;

    /** User input field */
    private EditText inputEditText;

    /** Button to submit message */
    private Button sendButton;

    /** Adapter for the RecyclerView */
    private MessageAdapter adapter;

    /** List of all chat messages */
    private List<Message> messages;

    /** Executor for background tasks (e.g., network) */
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    /** AppFacade singleton */
    private AppFacade appFacade;

    /** Current session ID for chat, -1 means new session */
    private int sessionId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai);

        recyclerView = findViewById(R.id.chatRecyclerView);
        inputEditText = findViewById(R.id.inputEditText);
        sendButton = findViewById(R.id.sendButton);

        messages = new ArrayList<>();
        adapter = new MessageAdapter(this, messages);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        appFacade = AppFacade.getInstance(getApplicationContext());

        sendButton.setOnClickListener(v -> {
            String userInput = inputEditText.getText().toString().trim();
            if (userInput.isEmpty()) return;

            addMessage(userInput, true);
            inputEditText.setText("");

            executor.execute(() -> {
                try {
                    ChatResponse response;
                    if (sessionId == -1) {
                        response = appFacade.askFromNewChat(userInput);
                        sessionId = response.getSessionId();
                    } else {
                        response = appFacade.askFromExistChat(sessionId, userInput);
                    }

                    String reply = response.getAnswer();
                    runOnUiThread(() -> addMessage(reply, false));
                } catch (Exception e) {
                    runOnUiThread(() -> addMessage("Error: " + e.getMessage(), false));
                }
            });
        });
    }

    /**
     * Adds a message to the chat UI and scrolls to the latest message.
     * @param content The message text
     * @param isFromUser True if sent by the user, false if from AI
     */
    private void addMessage(String content, boolean isFromUser) {
        messages.add(new Message(content, isFromUser));
        adapter.notifyItemInserted(messages.size() - 1);
        recyclerView.scrollToPosition(messages.size() - 1);
    }
}

