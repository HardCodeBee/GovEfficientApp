package com.example.govefficientapp.View.Coordinator;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.govefficientapp.R;

/**
 * Fragment of the top category view of reports
 * @author Remon CHENG
 */
public class CoordinatorDashboardReportsTop extends Fragment {

    // View Model for data cache
    private CoordinatorDataViewModel reportsNeedProceed;
    // Components in view
    private TextView submittedCountBubble;
    private TextView approvedCountBubble;
    private TextView workingCountBubble;
    private TextView doneCountBubble;
    private SwipeRefreshLayout swipeRefreshLayout;
    // Counts of each report status
    private int submittedCount;
    private int approvedCount;
    private int workingCount;
    private int doneCount;

    public CoordinatorDashboardReportsTop() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @return A new instance of fragment CoordinatorDashboardReportsTop.
     */
    public static CoordinatorDashboardReportsTop newInstance() {
        CoordinatorDashboardReportsTop fragment = new CoordinatorDashboardReportsTop();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        reportsNeedProceed = new ViewModelProvider(requireActivity()).get(CoordinatorDataViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_action_view_reports, container, false);
        setupClickListeners(view);
        submittedCountBubble = view.findViewById(R.id.submitted_count_bubble);
        approvedCountBubble = view.findViewById(R.id.approved_count_bubble);
        workingCountBubble = view.findViewById(R.id.working_count_bubble);
        doneCountBubble = view.findViewById(R.id.done_count_bubble);
        swipeRefreshLayout = view.findViewById(R.id.coordinator_dashboard_report_top_swiper);
        swipeRefreshLayout.setOnRefreshListener(() -> {
            updateAll();
            swipeRefreshLayout.setRefreshing(false);
        });
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        // Get all data
        updateSubmittedCount();
        updateApprovedCount();
        updateWorkingCount();
        updateDoneCount();
        // Set listener to update UI when list is changed
        reportsNeedProceed.getReportsListByCategory("SUBMITTED").observe(getViewLifecycleOwner(), submitted -> {
            if (submitted != null) {
                updateSubmittedCount();
                updateUI();
            }
        });
        reportsNeedProceed.getReportsListByCategory("APPROVED").observe(getViewLifecycleOwner(), approved -> {
            if (approved != null) {
                updateApprovedCount();
                updateUI();
            }
        });
        reportsNeedProceed.getReportsListByCategory("WORKING").observe(getViewLifecycleOwner(), working -> {
            if (working != null) {
                updateWorkingCount();
                updateUI();
            }
        });
        reportsNeedProceed.getReportsListByCategory("DONE").observe(getViewLifecycleOwner(), done -> {
            if (done != null) {
                updateDoneCount();
                updateUI();
            }
        });
    }

    /**
     * Internal Method. Update all counts numbers and update the UI.
     */
    private void updateAll() {
        reportsNeedProceed.updateList();
        updateSubmittedCount();
        updateApprovedCount();
        updateWorkingCount();
        updateDoneCount();
        updateUI();
    }
    /**
     * Internal method, update the count number of submitted reports.
     */
    private void updateSubmittedCount() {
        try {
            submittedCount = reportsNeedProceed.getReportsListByCategory("SUBMITTED").getValue().size();
        } catch (NullPointerException exception) {
            submittedCount = 0;
        }
    }

    /**
     * Internal method. Update the count number of submitted reports.
     */
    private void updateApprovedCount() {
        try {
            approvedCount = reportsNeedProceed.getReportsListByCategory("APPROVED").getValue().size();
        } catch (NullPointerException exception) {
            approvedCount = 0;
        }
    }

    /**
     * Internal method. Update the count number of working reports.
     */
    private void updateWorkingCount() {
        try {
            workingCount = reportsNeedProceed.getReportsListByCategory("WORKING").getValue().size();
        } catch (NullPointerException exception) {
            workingCount = 0;
        }
    }

    /**
     * Internal method. Update the count number of done reports.
     */
    private void updateDoneCount() {
        try {
            doneCount = reportsNeedProceed.getReportsListByCategory("DONE").getValue().size();
        } catch (NullPointerException exception) {
            doneCount = 0;
        }
    }

    /**
     * Internal method, update the count number on UI and set their visibility.
     */
    private void updateUI() {
        if (submittedCount > 0) {
            submittedCountBubble.setVisibility(View.VISIBLE);
            submittedCountBubble.setText(String.valueOf(submittedCount));
        } else {
            submittedCountBubble.setVisibility(View.INVISIBLE);
        }
        if (approvedCount > 0) {
            approvedCountBubble.setVisibility(View.VISIBLE);
            approvedCountBubble.setText(String.valueOf(approvedCount));
        } else {
            approvedCountBubble.setVisibility(View.INVISIBLE);
        }
        if (workingCount > 0) {
            workingCountBubble.setVisibility(View.VISIBLE);
            workingCountBubble.setText(String.valueOf(workingCount));
        } else {
            workingCountBubble.setVisibility(View.INVISIBLE);
        }
        if (doneCount > 0) {
            doneCountBubble.setVisibility(View.VISIBLE);
            doneCountBubble.setText(String.valueOf(doneCount));
        } else {
            doneCountBubble.setVisibility(View.INVISIBLE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        // Do a refresh when back to this fragment
        updateAll();
    }

    /**
     * Event listener for clicking on category.
     * @param view this view
     */
    private void setupClickListeners(View view) {
        view.findViewById(R.id.category_submitted).setOnClickListener(v -> {
            onCategorySelected(view,"SUBMITTED");
        });
        view.findViewById(R.id.category_approved).setOnClickListener(v -> {
            onCategorySelected(view,"APPROVED");
        });
        view.findViewById(R.id.category_working).setOnClickListener(v -> {
            onCategorySelected(view, "WORKING");
        });
        view.findViewById(R.id.category_done).setOnClickListener(v -> {
            onCategorySelected(view, "DONE");
        });
    }

    /**
     * Internal method. Using Navigator way to switch to list view.
     * @param view this view
     * @param selectedCategory the category that is pressed
     */
    private void onCategorySelected(View view, String selectedCategory) {
        Bundle args = new Bundle();
        args.putString("category", selectedCategory);
        NavController navController = Navigation.findNavController(view);
        navController.navigate(R.id.go_to_list, args);
    }
}