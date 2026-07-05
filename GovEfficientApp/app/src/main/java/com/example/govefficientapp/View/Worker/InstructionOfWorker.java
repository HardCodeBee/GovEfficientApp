package com.example.govefficientapp.View.Worker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.govefficientapp.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;


/**
 * Activity that displays work instructions for a specific assignment.
 * Shows the coordinator ID, instruction content, and assigned timestamp.
 * @author Howard Zhang
 */
public class    InstructionOfWorker extends AppCompatActivity {

    /** Button to return to the main worker screen */
    private FloatingActionButton btReturn;

    /** Text view showing the actual instruction content */
    private TextView tvInstruction;

    /** Text view displaying the ID of the coordinator who assigned the task */
    private TextView tvCoordinatorID;

    /** Text view showing when the assignment was assigned */
    private TextView tvAssignedAT;


    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_worker_instruction);// Load layout for instruction view


        // Bind UI elements to layout components
        btReturn = findViewById(R.id.worker_back_button_instruction);
        tvInstruction = findViewById(R.id.tv_instruction_wk_content);
        tvCoordinatorID = findViewById(R.id.tv_coordinator_instruction_wk_content);
        tvAssignedAT = findViewById(R.id.tv_assignedAT_instruction_wk_content);

        // Get worker email from previous activity (used for return navigation)
        String email = getIntent().getStringExtra("email");


        // Set content into the TextViews from Intent extras
        setText();

        // Return button: navigate back to WorkerActivity
        btReturn.setOnClickListener(v->{
            Intent intent = new Intent(this, WorkerActivity.class);
            intent.putExtra("email",email);
            finish();
        });

    }

    /**
     * Extracts values from intent extras and displays them in the respective TextViews.
     */
    private void setText(){
        String instruction = getIntent().getStringExtra("instruction");
        int coordinatorID = getIntent().getIntExtra("coordinatorID",-1);
        String assignedAT = getIntent().getStringExtra("assignedAT");

        String coordinatorIDStr = String.valueOf(coordinatorID);

        tvInstruction.setText(instruction);
        tvCoordinatorID.setText(coordinatorIDStr);
        tvAssignedAT.setText(assignedAT);
    }
}
