package com.example.govefficientapp.View.Coordinator;

import android.content.Context;
import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.R;

import java.util.List;
import java.util.Objects;

/**
 * A general list creator for reports.
 * @author Remon CHENG
 */
public class ReportsList extends Fragment implements CardReportAdapterCoordinator.OnButtonsClickListener {

    // Parameters
    private String category;
    // List to show
    private List<MaintenanceReport> reportsList;
    private CoordinatorDataViewModel reportsListAll;
    // Components
    private SwipeRefreshLayout swipeRefreshLayout;
    private TextView title;
    private RecyclerView listView;
    private CardReportAdapterCoordinator adapter;
    // Methods
    private OnWorkAssignedListener onWorkAssignedListener;
    private OnReportApprovedOrRejectedListener onReportApprovedOrRejectedListener;
    private OnViewClickedListener onViewClickedListener;
    private OnBackPressedCallback onBackPressedCallback;


    public ReportsList() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @return A new instance of fragment ReportsList.
     */
    public static ReportsList newInstance() {
        ReportsList fragment = new ReportsList();
        Bundle args = new Bundle();
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnWorkAssignedListener) {
            onWorkAssignedListener = (OnWorkAssignedListener) context;
        }
        if (context instanceof OnReportApprovedOrRejectedListener) {
            onReportApprovedOrRejectedListener = (OnReportApprovedOrRejectedListener) context;
        }
        if (context instanceof OnViewClickedListener) {
            onViewClickedListener = (OnViewClickedListener) context;
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            category = getArguments().getString("category");
            System.out.println(getTitle(category));
        }

        // Make back operation return to the top level
        setOnBackPressedCallback();
        // Load the list to show
        reportsListAll = new ViewModelProvider(requireActivity()).get(CoordinatorDataViewModel.class);
        reportsList = List.copyOf(Objects.requireNonNull(reportsListAll.getReportsListByCategory(category).getValue()));
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_report_list, container, false);
        // Set a refresh marker listener
        reportsListAll.isNeedRefresh().observe(getViewLifecycleOwner(), flag -> {
            if (flag) {
                refreshList();
                reportsListAll.clearNeedRefresh();
            }
        });
        // Initialize the title
        title = view.findViewById(R.id.coordinator_list_title);
        title.setText(category + ":");
        // Initialize the list view
        listView = view.findViewById(R.id.coordinator_reports_list);
        listView.setLayoutManager(new LinearLayoutManager(this.getContext()));
        adapter = new CardReportAdapterCoordinator(reportsList, this);
        listView.setAdapter(adapter);
        // Initialize the swipe refresh layout to support drag refresh
        swipeRefreshLayout = view.findViewById(R.id.report_list_swiper);
        swipeRefreshLayout.setOnRefreshListener(() -> {
            refreshList();
            swipeRefreshLayout.setRefreshing(false);
        });
        if (category.equals("SEARCH RESULT")) {
            swipeRefreshLayout.setEnabled(false);
        }
        return view;
    }

    /**
     * Internal method. Get the title to show by category parameter.
     * @param category category in string
     * @return title string (with :)
     */
    private String getTitle(String category) {
        switch (category) {
            case "SUBMITTED": {
                return "New Reports:";
            }
            case "APPROVED": {
                return "Assign Required:";
            }
            case "WORKING": {
                return "Working:";
            }
            case "DONE": {
                return "Done:";
            }
            case "SEARCH RESULT": {
                return "Search Result:";
            }
            default: {
                return "";
            }
        }
    }
    @Override
    public void onDestroy() {
        reportsListAll.clearSearchResult();
        super.onDestroy();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // Try to avoid unexpected behaviours
        if (onBackPressedCallback != null) {
            onBackPressedCallback.remove();
        }
    }

    /**
     * Refresh the list in cache and show the new list on screen.
     */
    private void refreshList() {
        reportsListAll.updateList();
        try {
            reportsList = List.copyOf(reportsListAll.getReportsListByCategory(category).getValue());
        } catch (NullPointerException | IllegalArgumentException exception) {
            reportsList = null;
        }
        adapter.updateData(reportsList);
    }

    @Override
    public void onViewClick(int position) {
        MaintenanceReport clickedReport = reportsList.get(position);
        onViewClickedListener.onViewClicked(clickedReport);
        NavController navController = Navigation.findNavController(this.requireView());
        navController.navigate(R.id.action_report_list_to_reportDetailView);
    }

    @Override
    public void onAssignClick(int position) {
        onWorkAssignedListener.onAssigned(reportsList.get(position));
    }

    @Override
    public void onApproveClick(int position) {
        MaintenanceReport clickedReport = reportsList.get(position);
        onReportApprovedOrRejectedListener.onReportApproved(clickedReport);
        refreshList();
    }

    @Override
    public void onRejectClick(int position) {
        MaintenanceReport clickedReport = reportsList.get(position);
        onReportApprovedOrRejectedListener.onReportRejected(clickedReport);
        refreshList();
    }

    /**
     * A call back interface to let Activity deal with implementation.
     */
    interface OnWorkAssignedListener {
        /**
         * Assign this report to worker.
         * @param report clicked report
         */
        void onAssigned(MaintenanceReport report);
    }

    /**
     * A call back interface to let Activity deal with implementation
     */
    interface OnViewClickedListener {
        /**
         * Listener for clicking on View button.
         * @param report clicked report
         */
        void onViewClicked(MaintenanceReport report);
    }
    /**
     * A call back interface to let Activity deal with implementation
     */
    interface OnReportApprovedOrRejectedListener {
        /**
         * Listener for clicking on Approve button.
         * @param report clicked report
         */
        void onReportApproved(MaintenanceReport report);

        /**
         * Listener for clicking on Reject button.
         * @param report clicked report
         */
        void onReportRejected(MaintenanceReport report);
    }

    /**
     * Set a listener to make system back button to return to the upper level.
     */
    private void setOnBackPressedCallback() {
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
    public void onResume() {
        super.onResume();
        // Avoid unexpected behaviors
        refreshList();
        setOnBackPressedCallback();
    }
}