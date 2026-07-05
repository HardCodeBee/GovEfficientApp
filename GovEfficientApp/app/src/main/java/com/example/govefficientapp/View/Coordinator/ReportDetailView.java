package com.example.govefficientapp.View.Coordinator;

import android.content.Context;
import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;
import com.example.govefficientapp.R;

import java.util.Arrays;
import java.util.List;

/**
 * The report viewing fragment for coordinator.
 * @author Remon CHENG
 */
public class ReportDetailView extends Fragment {

    // View Model
    private CoordinatorDataViewModel reportsContainer;
    // Components
    private TextView titleView;
    private TextView statusView;
    private ProgressTracker progressTrackerView;
    private TextView positionView;
    private TextView descriptionView;
    private View commentDivider;
    private TextView commentTitleView;
    private TextView commentView;
    private Button approveButton;
    private Button rejectButton;
    private Button assignButton;
    private Button markAsDoneButton;
    // Methods
    private OnBackPressedCallback onBackPressedCallback;
    private OnButtonsClickListener listener;
    private GetWorkerName nameGetter;

    public ReportDetailView() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @return A new instance of fragment ReportDetailView.
     */
    public static ReportDetailView newInstance() {
        ReportDetailView fragment = new ReportDetailView();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnButtonsClickListener) {
            listener = (OnButtonsClickListener) context;
        } else {
            throw new ClassCastException(context + " MUST implement OnButtonsClickListener");
        }
        if (context instanceof GetWorkerName) {
            nameGetter = (GetWorkerName) context;
        } else {
            throw new ClassCastException(context + " MUST implement GetWorkerName");
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
        // Set system back button to go back to upper level
        onBackPressedCallback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                NavController navController = Navigation.findNavController(requireView());
                navController.navigateUp();
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(this, onBackPressedCallback);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_report_detail_view, container, false);
        // Initialize all components
        titleView = view.findViewById(R.id.coordinator_report_detail_title);
        statusView = view.findViewById(R.id.coordinator_report_detail_status);
        progressTrackerView = view.findViewById(R.id.coordinator_report_detail_progress_tracker);
        positionView = view.findViewById(R.id.coordinator_report_detail_position);
        descriptionView = view.findViewById(R.id.coordinator_report_detail_description);
        commentDivider = view.findViewById(R.id.coordinator_report_comment_divider);
        commentTitleView = view.findViewById(R.id.coordinator_report_detail_further_comment_title);
        commentView = view.findViewById(R.id.coordinator_report_detail_further_comment);
        approveButton = view.findViewById(R.id.coordinator_report_detail_approve_button);
        rejectButton = view.findViewById(R.id.coordinator_report_detail_reject_button);
        assignButton = view.findViewById(R.id.coordinator_report_detail_assign_button);
        markAsDoneButton = view.findViewById(R.id.coordinator_report_detail_mark_as_done_button);

        // Retrieve data to show
        reportsContainer = new ViewModelProvider(requireActivity()).get(CoordinatorDataViewModel.class);
        MaintenanceReport report = reportsContainer.getReportToShow();
        showReport(report);

        // Refresh the report page if it is updated
        reportsContainer.isNeedRefresh().observe(getViewLifecycleOwner(), flag -> {
            if (flag) {
                showReport(report);
                reportsContainer.clearNeedRefresh();
            }
        });

        // Set button click listeners
        approveButton.setOnClickListener(v -> {
            listener.onReportApproved(report);
            showReport(report);
        });
        rejectButton.setOnClickListener(v -> {
            listener.onReportRejected(report);
            showReport(report);
        });
        assignButton.setOnClickListener(v -> {
            listener.onAssigned(report);
            showReport(report);
        });
        markAsDoneButton.setOnClickListener(v -> {
            listener.onMarkAsDone(report);
        });
        return view;
    }

    /**
     * Separate the logic of click behaviors to avoid passing too much arguments.
     */
    interface OnButtonsClickListener {
        /**
         * Approve the report.
         * @param report selected report
         */
        void onReportApproved(MaintenanceReport report);
        /**
         * Reject the report.
         * @param report selected report
         */
        void onReportRejected(MaintenanceReport report);
        /**
         * Assign the report to workers.
         * @param report selected report
         */
        void onAssigned(MaintenanceReport report);
        /**
         * Mark the report as done.
         * @param report selected report
         */
        void onMarkAsDone(MaintenanceReport report);
    }

    /**
     * Get workers name. Use this to show the name of workers that are assigned this report.
     */
    interface GetWorkerName {
        /**
         * Get all workers that are assigned this work.
         * @param assignment the work object
         * @return the workers' names
         */
        String getAssignedWorkerName(Assignment assignment);
    }

    /**
     * Core logic to setup everything in this page.
     * @param report the report to show
     */
    private void showReport(MaintenanceReport report) {
        titleView.setText("#" + report.getReportId() + ": " + report.getIssueType().toString());
        statusView.setText(report.getCurrentStatus().toString());
        positionView.setText("Latitude: " + report.getLatitude() + " | Longtitude: " + report.getLongitude());
        descriptionView.setText("Description: " + report.getDescription());
        Assignment assignment = null;
        if (report.getCurrentStatus() == ReportStatus.WORKING) {
            assignment = reportsContainer.getAssignmentToShow();
        }
        // Set components visibility
        List<String> descriptions = Arrays.asList("", "", "", "", "");
        switch (report.getCurrentStatus()) {
            case WORKING: {
                commentDivider.setVisibility(View.VISIBLE);
                commentTitleView.setVisibility(View.VISIBLE);
                commentView.setVisibility(View.VISIBLE);
                approveButton.setVisibility(View.GONE);
                rejectButton.setVisibility(View.GONE);
                assignButton.setVisibility(View.GONE);
                markAsDoneButton.setVisibility(View.GONE);
                commentTitleView.setText("Detail:");
                commentView.setText("Assigned to: " + nameGetter.getAssignedWorkerName(assignment) + "\n"
                        + "Instruction: " + assignment.getInstruction());
                break;
            }
            case APPROVED: {
                commentDivider.setVisibility(View.GONE);
                commentTitleView.setVisibility(View.GONE);
                commentView.setVisibility(View.GONE);
                approveButton.setVisibility(View.GONE);
                rejectButton.setVisibility(View.GONE);
                assignButton.setVisibility(View.VISIBLE);
                markAsDoneButton.setVisibility(View.GONE);
                break;
            }
            case SUBMITTED: {
                commentDivider.setVisibility(View.GONE);
                commentTitleView.setVisibility(View.GONE);
                commentView.setVisibility(View.GONE);
                approveButton.setVisibility(View.VISIBLE);
                rejectButton.setVisibility(View.VISIBLE);
                assignButton.setVisibility(View.GONE);
                markAsDoneButton.setVisibility(View.GONE);
                break;
            }
            case REJECTED: {
                commentDivider.setVisibility(View.VISIBLE);
                commentTitleView.setVisibility(View.GONE);
                commentView.setVisibility(View.GONE);
                approveButton.setVisibility(View.GONE);
                rejectButton.setVisibility(View.GONE);
                assignButton.setVisibility(View.GONE);
                markAsDoneButton.setVisibility(View.GONE);
                break;
            }
            default: {
                commentDivider.setVisibility(View.GONE);
                commentTitleView.setVisibility(View.GONE);
                commentView.setVisibility(View.GONE);
                approveButton.setVisibility(View.GONE);
                rejectButton.setVisibility(View.GONE);
                assignButton.setVisibility(View.GONE);
                markAsDoneButton.setVisibility(View.GONE);
                break;
            }
        }
        progressTrackerView.setStatusAndDescriptions(report.getCurrentStatus(), descriptions);
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Try to avoid unexpected behaviours
        if (onBackPressedCallback != null) {
            onBackPressedCallback.remove();
        }
        reportsContainer.clearReportAndAssignmentToShow();
    }
}