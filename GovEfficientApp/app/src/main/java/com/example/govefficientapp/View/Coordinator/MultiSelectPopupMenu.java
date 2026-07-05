package com.example.govefficientapp.View.Coordinator;

import android.app.AlertDialog;
import android.content.Context;

import androidx.annotation.NonNull;

import com.example.govefficientapp.R;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * A multi select popup menu component. You need to implement getLabel() in SelectableItem interface
 * so the popup menu can get strings to put into the menu.
 * @param <T> the type of the items in selector.
 * @author Remon CHENG
 */
public class MultiSelectPopupMenu<T extends MultiSelectPopupMenu.SelectableItem> {
    private final Context context;
    // Selector window title
    private String title;
    // Items to be selected
    private List<T> items;
    // The return value
    private Consumer<List<T>> onConfirm;
    // Track select status
    private boolean[] checkedItems;

    /**
     * Constructor of this popup menu.
     * @param context activity context
     */
    public MultiSelectPopupMenu(@NonNull Context context) {
        this.context = context;
    }

    /**
     * Setup popup menu title.
     * @param title title
     * @return popup menu instance
     */
    public MultiSelectPopupMenu<T> setTitle(String title) {
        this.title = title;
        return this;
    }

    /**
     * Setup and initialize the list for select.
     * @param items an item list
     * @return popup menu instance
     */
    public MultiSelectPopupMenu<T> setItems(List<T> items) {
        this.items = items;
        this.checkedItems = new boolean[items.size()];
        return this;
    }

    /**
     * Setup the call back when pressing confirm button.
     * @param listener the call back listener to receive selected items
     * @return popup menu instance
     */
    public MultiSelectPopupMenu<T> setOnConfirmListener(Consumer<List<T>> listener) {
        this.onConfirm = listener;
        return this;
    }

    /**
     * Show the popup menu. Make sure you passed the context to this.
     */
    public void show() {

        // Convert string array to labels to show
        String[] itemLabels = items.stream()
                .map(SelectableItem::getLabel)
                .toArray(String[]::new);

        // Build the menu
        new AlertDialog.Builder(context, R.style.MultiselectPopupMenu)
                .setTitle(title)
                // Update the array records which one is checked
                .setMultiChoiceItems(itemLabels, checkedItems, (menu, which, isChecked) -> {
                    checkedItems[which] = isChecked;
                })
                // Setup confirm button
                .setPositiveButton("Confirm", (dialog, which) -> {
                    List<T> selected = new ArrayList<>();
                    for (int i = 0; i < checkedItems.length; i++) {
                        if (checkedItems[i]) {
                            selected.add(items.get(i));
                        }
                    }
                    onConfirm.accept(selected);
                })
                // Setup back button, don't need listener for this
                .setNegativeButton("Back", null)
                .show();
    }

    public interface SelectableItem {
        /**
         * Tell the popup menu how to get the text for showing from each item in your list.
         * @return a string for show
         */
        String getLabel();
    }
}
