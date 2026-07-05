package com.example.govefficientapp.View.Coordinator;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.UserDAO.User;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * This class is for a better cache management and retrieving.
 * It includes submitted reports and approved reports, also the search result.
 * @author Remon CHENG
 */
public class CoordinatorDataViewModel extends ViewModel {
    // Data list
    private MutableLiveData<List<MaintenanceReport>> submittedReport;
    private MutableLiveData<List<MaintenanceReport>> approvedReport;
    private MutableLiveData<List<MaintenanceReport>> workingReport;
    private MutableLiveData<List<MaintenanceReport>> doneReport;
    private MutableLiveData<List<MaintenanceReport>> searchResult;
    // Markers
    private MutableLiveData<Boolean> needRefresh;
    // Scheduler task for refresh
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    // Methods
    private CoordinatorGetReports getReports;
    private MaintenanceReport reportToShow;
    private Assignment assignmentToShow;

    /**
     * This default constructor must remain empty!!
     */
    public CoordinatorDataViewModel() {
    }

    /**
     * Initialize the view model after created.
     * @param context the activity that this view model attached to
     */
    void initializeData(Context context) {
        submittedReport = new MutableLiveData<>();
        approvedReport = new MutableLiveData<>();
        workingReport = new MutableLiveData<>();
        doneReport = new MutableLiveData<>();
        searchResult = new MutableLiveData<>();
        needRefresh = new MutableLiveData<>(false);
        if (context instanceof CoordinatorGetReports)  {
            getReports = (CoordinatorGetReports) context;
        } else {
            throw new ClassCastException(context + " MUST implement CoordinatorGetReports");
        }
        submittedReport.setValue(getReports.getSubmitted());
        approvedReport.setValue(getReports.getApproved());
        workingReport.setValue(getReports.getWorking());
        doneReport.setValue(getReports.getWorking());
        startPeriodicUpdate();
    }

    /**
     * Get the live data for refresh marker to observe, you can set a listener to do something when it is changed.
     * @return marker live data object
     */
    LiveData<Boolean> isNeedRefresh() {
        return needRefresh;
    }

    /**
     * Set the refresh marker to true.
     */
    void setNeedRefresh() {
        needRefresh.setValue(true);
    }

    /**
     * Set the refresh marker to false.
     */
    void clearNeedRefresh() {
        needRefresh.setValue(false);
    }

    /**
     * Internal method. Start timer to update lists periodically.
     */
    void startPeriodicUpdate() {
        scheduler.scheduleWithFixedDelay(this::updateList, 30, 30, TimeUnit.SECONDS);
    }

    /**
     * Update all lists in view model manually. Search result list is not included here because
     * it use set-get logic instead of periodically update.
     */
    void updateList() {
        submittedReport.postValue(getReports.getSubmitted());
        approvedReport.postValue(getReports.getApproved());
        workingReport.postValue(getReports.getWorking());
        doneReport.postValue(getReports.getDone());
    }

    /**
     * Save the search result to the view model. Only the last save count.
     * @param reportList search result list
     */
    void setSearchResult(List<MaintenanceReport> reportList) {
        this.searchResult.setValue(reportList);
    }

    /**
     * Clear the search result cached in this view model.
     */
    void clearSearchResult() {
        List<MaintenanceReport> empty = new ArrayList<>();
        this.searchResult.setValue(empty);
    }

    /**
     * Retrieve cached reports list by category.
     * @param category category in Sting, all capital
     * @return list of report
     */
    LiveData<List<MaintenanceReport>> getReportsListByCategory(String category) {
        switch (category) {
            case "SUBMITTED": {
                return submittedReport;
            }
            case "APPROVED": {
                return approvedReport;
            }
            case "WORKING": {
                return workingReport;
            }
            case "DONE": {
                return doneReport;
            }
            case "SEARCH RESULT": {
                return searchResult;
            }
            default: {
                return null;
            }
        }
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        // Shut down the scheduler task to avoid memory leak
        scheduler.shutdown();
    }

    /**
     * Get the cached Report in this view model.
     * @return cached report
     */
    MaintenanceReport getReportToShow() {
        return reportToShow;
    }

    /**
     * Save a Report to this view model. Only the last one will be cached.
     * @param report the report to be cached
     */
    public void setReportToShow(MaintenanceReport report) {
        reportToShow = report;
    }

    /**
     * Clear the cached Report and Assignment.
     */
    public void clearReportAndAssignmentToShow() {
        reportToShow = null;
        clearAssignmentToShow();
    }

    /**
     * Get the cached Assignment in this view model.
     * @return cached assignment
     */
    public Assignment getAssignmentToShow() {
        return assignmentToShow;
    }

    /**
     * Save a Assignment to this view model. Only the last save count.
     * @param assignment the assignment to be cached
     */
    void setAssignmentToShow(Assignment assignment) {
        assignmentToShow = assignment;
    }

    /**
     * Clear the cached Assignment in this view model.
     */
    void clearAssignmentToShow() {
        assignmentToShow = null;
    }

    /**
     * Avoid using context in view model. Owner Activity should implement this.
     */
    public interface CoordinatorGetReports {
        /**
         * Get all submitted reports
         * @return list of submitted reports
         */
        List<MaintenanceReport> getSubmitted();
        /**
         * Get all approved reports
         * @return list of approved reports
         */
        List<MaintenanceReport> getApproved();
        /**
         * Get all working reports
         * @return list of working reports
         */
        List<MaintenanceReport> getWorking();
        /**
         * Get all done reports
         * @return list of done reports
         */
        List<MaintenanceReport> getDone();
    }

}
