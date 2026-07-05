package com.example.govefficientapp.View.Coordinator;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.example.govefficientapp.Facade.AppFacade; // Adjust this package if needed
import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.ReportStatus;
import com.example.govefficientapp.Model.UserDAO.*;
import com.example.govefficientapp.R;
import com.example.govefficientapp.View.AI.AIActivity;
import com.example.govefficientapp.View.LoginActivity;
import com.example.govefficientapp.View.Map.ReportMapActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

/**
 * The main activity for coordinator. Some implementations are meant to be override methods with
 * same name in multiple interfaces in order to reuse the code.
 * @author Remon CHENG
 */
public class CoordinatorActivity extends AppCompatActivity implements ReportsList.OnWorkAssignedListener, ReportsList.OnReportApprovedOrRejectedListener, ReportsList.OnViewClickedListener, CoordinatorDataViewModel.CoordinatorGetReports, CoordinatorDashboardSearch.Searching, ReportDetailView.OnButtonsClickListener, ReportDetailView.GetWorkerName {

    // APP Facade
    private AppFacade appFacade;
    // View Model
    private CoordinatorDataViewModel reportsContainer;
    // Parameters
    private int lastNavigatorID = -1;
    private User currentUser;
    // Components
    private BottomNavigationView bottomNavigationBar;
    private FloatingActionButton backButton;
    // Listeners
    private OnBackPressedCallback onBackPressedCallbackMain;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_coordinator);

        // Apply window insets to the root coordinator layout.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.coordinator_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Retrieve the singleton instance of AppFacade.
        // This allows the Coordinator activity to access centralized business logic.
        appFacade = AppFacade.getInstance(getApplicationContext());
        // Example: Fetch coordinator-specific data from the Facade.
        // Uncomment and implement getCoordinatorData() in AppFacade as needed.
        // List<String> coordinatorData = appFacade.getCoordinatorData();
        // Process or display the data as required in your coordinator view.

        // Get current user
        currentUser = appFacade.getCurrentLoginUser();
        // Bind NavHostFragment and NavController, so navigator can deal with fragment switching
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.coordinator_dashboard_main);
        assert navHostFragment != null;
        NavController navController = navHostFragment.getNavController();
        bottomNavigationBar = findViewById(R.id.coordinatorBottomNavigationView);
        NavigationUI.setupWithNavController(bottomNavigationBar, navController);
        // Setup statistic button
        bottomNavigationBar.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.action_view_statistic) {
                Intent intent = new Intent(CoordinatorActivity.this, ReportMapActivity.class);
                startActivity(intent);
                return true;
            } else {
                // Other menu items remain default
                NavigationUI.onNavDestinationSelected(item, navController);
                return true;
            }
        });
        // Listen to the navigator destination for refresh when return
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            // Exclude statistic map menu item
            if (destination.getId() != R.id.action_view_statistic) {
                lastNavigatorID = destination.getId();
            }
            // Hide the navigation bar to prevent unexpected switching
            if ((destination.getId() == R.id.action_search) || (destination.getId() == R.id.action_view_reports)) {
                bottomNavigationBar.setVisibility(View.VISIBLE);
            } else {
                bottomNavigationBar.setVisibility(View.GONE);
            }
        });
        if (savedInstanceState == null) {
            bottomNavigationBar.setSelectedItemId(R.id.action_view_reports);
        }

        // Setup the global back button
        backButton = findViewById(R.id.coordinator_back_button);
        backButton.setOnClickListener(v -> {
            if (onTop(navController)) {
                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                startActivity(intent);
                finish();
            } else {
                navController.navigateUp();
            }
        });
        onBackPressedCallbackMain = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (onTop(navController)) {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                    startActivity(intent);
                    finish();
                }
            }
        };
        this.getOnBackPressedDispatcher().addCallback(onBackPressedCallbackMain);

        // Create ViewModel and initialize
        reportsContainer = new ViewModelProvider(this).get(CoordinatorDataViewModel.class);
        reportsContainer.initializeData(this);

    }

    private boolean onTop(NavController navController) {
        return (navController.getCurrentDestination()) != null && ((navController.getCurrentDestination().getId() == R.id.action_view_reports) || (navController.getCurrentDestination().getId() == R.id.action_search));
    }
    // This part is from Howard Zhang, the function is set up a menu at top right corner
    // for logout operation.
    // Section start

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu from XML (menu_main.xml) and add items to the app bar
        getMenuInflater().inflate(R.menu.menu_main, menu);
        // Display the menu
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Check if the selected item is the "logout" menu item
        if (item.getItemId() == R.id.action_logout) {
            // Stop the data stream (if your app has an ongoing background service or stream)
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            // Indicate the item was handled
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    // Section End
    @Override
    public void onResume() {
        super.onResume();
        // Refresh the navigation bar status
        if (lastNavigatorID != -1) {
            bottomNavigationBar.setSelectedItemId(lastNavigatorID);
        }
    }

    @Override
    public void onDestroy() {
        // Stop background tasks and remove callbacks
        appFacade.stopStream();
        onBackPressedCallbackMain.remove();
        super.onDestroy();
    }

    @Override
    public void onAssigned(MaintenanceReport report) {
        // Get all workers and pop the selection menu
        List<User> cachedWorkerList = appFacade.coordinatorGetAllWorker();
        MultiSelectPopupMenu<User> workerSelector = new MultiSelectPopupMenu<>(this);
        workerSelector
                .setTitle("Assign to...")
                .setItems(cachedWorkerList)
                .setOnConfirmListener(selected -> {
                    if (selected == null || selected.isEmpty()) {
                        Toast.makeText(this, "No worker selected!", Toast.LENGTH_SHORT).show();
                    } else {
                        // Call another popup menu to input instructions
                        askForInstruction(report, selected, workerSelector);
                    }
                })
                .show();
    }

    @Override
    public void onMarkAsDone(MaintenanceReport report) {
        // Redundant for now
    }

    /**
     * Use this with the method onAssigned(). Create a new popup for collecting instructions to be input.
     * After click confirm it will call facade method to assign the work.
     * @param clickedReport the report need to be assigned
     * @param selectedWorker the worker that be assigned
     * @param workerSelector the worker multi select popup, in case want to go back
     */
    void askForInstruction(MaintenanceReport clickedReport, List<User> selectedWorker, MultiSelectPopupMenu<User> workerSelector) {
        final EditText input = new EditText(this);
        new AlertDialog.Builder(this)
                .setTitle("Instruction:")
                .setView(input)
                .setPositiveButton("Confirm", (dialog, which) -> {
                    Toast.makeText(this, "Report " + clickedReport.getReportId() + " assigned!", Toast.LENGTH_SHORT).show();
                    appFacade.coordinatorAssignWorkToWorks(currentUser, clickedReport, selectedWorker, input.getText().toString());
                    reportsContainer.setAssignmentToShow(appFacade.gerAssignmentById(clickedReport.getAssignmentId()));
                    reportsContainer.setNeedRefresh();
                })
                .setNegativeButton("Back", (dialog, which) -> workerSelector.show())
                .show();
    }

    @Override
    public void searchFor(String date, IssueType issueType, Integer latitude, Integer longitude) {
        List<MaintenanceReport> searchResult = appFacade.searchReports(date, issueType, latitude, longitude);
        reportsContainer.setSearchResult(searchResult);
    }

    @Override
    public void callAI() {
        Intent intent = new Intent(this, AIActivity.class);
        intent.putExtra("email", currentUser.getEmail());
        intent.putExtra("id", currentUser.getUserId());
        startActivity(intent);
    }

    @Override
    public List<MaintenanceReport> getSubmitted() {
        return appFacade.coordinatorGetAllSubmittedReports();
    }

    @Override
    public List<MaintenanceReport> getApproved() {
        return appFacade.coordinatorGetAllApprovedReports();
    }

    @Override
    public List<MaintenanceReport> getWorking() {
        return appFacade.coordinatorGetAllWorkingReports();
    }

    @Override
    public List<MaintenanceReport> getDone() {
        return appFacade.coordinatorGetAllFinishedReports();
    }

    @Override
    public void onReportApproved(MaintenanceReport report) {
        appFacade.coordinatorApproveReport(report);
    }

    @Override
    public void onReportRejected(MaintenanceReport report) {
        appFacade.coordinatorRejectReport(report);
    }

    @Override
    public void onViewClicked(MaintenanceReport report) {
        reportsContainer.setReportToShow(report);
        if (report.getCurrentStatus() == ReportStatus.WORKING) {
            reportsContainer.setAssignmentToShow(appFacade.gerAssignmentById(report.getAssignmentId()));
        }
    }

    @Override
    public String getAssignedWorkerName(Assignment assignment) {
        String names = "";
        for (int workerID:
                assignment.getWorkerIdList()) {
                names = names + appFacade.gerUserById(workerID).getName() + ", ";
        }
        names = names.substring(0, names.length() - 3);
        return names;
    }
}
