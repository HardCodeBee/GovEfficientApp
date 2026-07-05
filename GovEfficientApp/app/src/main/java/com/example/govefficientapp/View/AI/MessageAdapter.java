package com.example.govefficientapp.View.AI;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.govefficientapp.R;

import java.util.List;


/**
 * RecyclerView adapter that displays chat messages in a conversation UI.
 * Supports two different view types: messages from the user and messages from the AI.
 * @author Howard Zhang
 */
public class MessageAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /** List of messages to be displayed */
    private final List<Message> messageList;

    /** Context used for inflating layouts */
    private final Context context;


    /**
     * Constructor for the adapter.
     *
     * @param context  application or activity context
     * @param messages list of messages to display
     */
    public MessageAdapter(Context context, List<Message> messages) {
        this.context = context;
        this.messageList = messages;
    }


    /**
     * Determines the view type for a given message.
     *
     * @param position index of the item in the message list
     * @return 0 if message is from the user, 1 if from AI
     */
    @Override
    public int getItemViewType(int position) {
        return messageList.get(position).isFromUser() ? 0 : 1;
    }


    /**
     * Inflates the appropriate layout based on message type.
     *
     * @param parent   parent view group
     * @param viewType 0 for user message, 1 for AI message
     * @return appropriate ViewHolder for the message
     */
    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        if (viewType == 0) {
            View view = inflater.inflate(R.layout.item_message_user, parent, false);
            return new UserMessageViewHolder(view);
        } else {
            View view = inflater.inflate(R.layout.item_message_ai, parent, false);
            return new AIMessageViewHolder(view);
        }
    }


    /**
     * Binds the message data to the corresponding view.
     *
     * @param holder   the ViewHolder to bind data to
     * @param position index of the message in the list
     */
    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        Message msg = messageList.get(position);
        if (holder instanceof UserMessageViewHolder) {
            ((UserMessageViewHolder) holder).textMessage.setText(msg.getContent());
        } else {
            ((AIMessageViewHolder) holder).textMessage.setText(msg.getContent());
        }
    }


    /**
     * Returns the total number of messages in the list.
     */
    @Override
    public int getItemCount() {
        return messageList.size();
    }


    /**
     * ViewHolder for user messages (aligned right in the UI).
     */
    private static class UserMessageViewHolder extends RecyclerView.ViewHolder {
        TextView textMessage;
        public UserMessageViewHolder(@NonNull View itemView) {
            super(itemView);
            textMessage = itemView.findViewById(R.id.textMessage);
        }
    }


    /**
     * ViewHolder for AI messages (aligned left in the UI).
     */
    private static class AIMessageViewHolder extends RecyclerView.ViewHolder {
        TextView textMessage;
        public AIMessageViewHolder(@NonNull View itemView) {
            super(itemView);
            textMessage = itemView.findViewById(R.id.textMessage);
        }
    }
}
