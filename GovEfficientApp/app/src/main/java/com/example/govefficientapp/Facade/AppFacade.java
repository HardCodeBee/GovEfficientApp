package com.example.govefficientapp.Facade;

import android.content.Context;

import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.ChatHistoryDAO.ChatResponse;
import com.example.govefficientapp.Model.DataRepository;
import com.example.govefficientapp.Model.MaintenanceReportDAO.IssueType;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Service.ChatService;
import com.example.govefficientapp.Service.CitizenService;
import com.example.govefficientapp.Service.CoordinatorService;
import com.example.govefficientapp.Service.GeneralService;
import com.example.govefficientapp.Service.SearchService;
import com.example.govefficientapp.Service.WorkerService;

import java.util.ArrayList;
import java.util.List;

/**
 * AppFacade provides a unified interface to the core services of the Smart Reporting for City Maintenance application.
 * <p>
 * Implements the Singleton pattern to centralize access to Citizen, Worker, Coordinator, Search,
 * General, and Chat services. Supports injection of a test instance for unit testing.
 * @author Boliang Liu
 */
public class AppFacade {
    /**
     * Singleton instance of AppFacade used by production code.
     */
    private static AppFacade instance;

    /**
     * Test instance of AppFacade for injecting mocks during unit tests.
     */
    private static AppFacade testInstance = null;

    /** Service handling citizen report operations. */
    private final CitizenService citizenService;
    /** Service handling worker assignment operations. */
    private final WorkerService workerService;
    /** Service handling coordinator workflows for reports and assignments. */
    private final CoordinatorService coordinatorService;
    /** Service providing search functionality over maintenance reports. */
    private final SearchService searchService;
    /** General utility service for shared operations and state. */
    private final GeneralService generalService;
    /** Service managing chat sessions and history. */
    private final ChatService chatService;
    /** Android Context for initializing services and resource access. */
    private final Context context;

    /**
     * Private constructor to enforce Singleton usage and support dependency injection.
     *
     * @param citizenService     CitizenService for report creation and submission
     * @param workerService      WorkerService for assignment handling
     * @param coordinatorService CoordinatorService for approval and assignment workflows
     * @param searchService      SearchService for advanced report querying
     * @param generalService     GeneralService for shared application state and utilities
     * @param chatService        ChatService for AI chat interactions
     * @param context            Android Context for resource and repository initialization
     */
    private AppFacade(
            CitizenService citizenService,
            WorkerService workerService,
            CoordinatorService coordinatorService,
            SearchService searchService,
            GeneralService generalService,
            ChatService chatService,
            Context context) {
        this.citizenService = citizenService;
        this.workerService = workerService;
        this.coordinatorService = coordinatorService;
        this.searchService = searchService;
        this.generalService = generalService;
        this.chatService = chatService;
        this.context = context;
    }

    /**
     * Provides the singleton AppFacade instance, initializing services via DataRepository if needed.
     * If a test instance has been injected via setInstance(), it will be returned instead.
     *
     * @param context Android Context used to initialize the DataRepository and services
     * @return Singleton AppFacade instance (or injected test instance)
     */
    public static AppFacade getInstance(Context context) {
        if (testInstance != null) {
            return testInstance;
        }

        if (instance == null) {
            DataRepository dataRepository = DataRepository.getInstance(context);
            instance = new AppFacade(
                    dataRepository.getCitizenService(),
                    dataRepository.getWorkerService(),
                    dataRepository.getCoordinatorService(),
                    dataRepository.getSearchService(),
                    dataRepository.getGeneralService(),
                    dataRepository.getChatService(),
                    context
            );
        }
        return instance;
    }

    // ---------------------- Coordinator Functions ----------------------

    /**
     * Assigns work instructions for a specific maintenance report to one or more workers.
     * Creates an Assignment entity and records it in the report.
     *
     * @param coordinator  User acting as coordinator assigning the work
     * @param report       MaintenanceReport to which the assignment applies
     * @param workerList   List of User objects representing workers
     * @param instruction  Textual instructions for the workers
     * @return true if the assignment was successfully created and applied; false otherwise
     */
    public boolean coordinatorAssignWorkToWorks(
            User coordinator,
            MaintenanceReport report,
            List<User> workerList,
            String instruction) {
        int coordinatorId = coordinator.getUserId();
        int reportID = report.getReportId();

        ArrayList<Integer> workerIDList = new ArrayList<>();
        for (User worker : workerList) {
            workerIDList.add(worker.getUserId());
        }

        Assignment assignment = coordinatorService.createAssignment(
                workerIDList, instruction, reportID, coordinatorId);
        report.setAssignmentId(assignment.getAssignmentId());
        return coordinatorService.assignWorkToWorkers(reportID, assignment);
    }

    /**
     * Overloaded variant: assigns work using raw IDs rather than User objects.
     *
     * @param coordinatorId Integer ID of the coordinator
     * @param reportId      Integer ID of the maintenance report
     * @param workerList    List of User objects representing workers
     * @param instruction   Textual instructions for the workers
     * @return true if the assignment was successfully created and applied; false otherwise
     */
    public boolean coordinatorAssignWorkToWorks(
            Integer coordinatorId,
            Integer reportId,
            List<User> workerList,
            String instruction) {
        ArrayList<Integer> workerIDList = new ArrayList<>();
        for (User worker : workerList) {
            workerIDList.add(worker.getUserId());
        }

        Assignment assignment = coordinatorService.createAssignment(
                workerIDList, instruction, reportId, coordinatorId);
        return coordinatorService.assignWorkToWorkers(reportId, assignment);
    }

    /**
     * Approves a submitted maintenance report, transitioning its status to APPROVED.
     *
     * @param report MaintenanceReport to approve
     * @return true if the report status was successfully updated; false otherwise
     */
    public boolean coordinatorApproveReport(MaintenanceReport report) {
        return coordinatorService.approveReport(report.getReportId());
    }

    /**
     * Rejects a submitted maintenance report, transitioning its status to REJECTED.
     *
     * @param report MaintenanceReport to reject
     * @return true if the report status was successfully updated; false otherwise
     */
    public boolean coordinatorRejectReport(MaintenanceReport report) {
        return coordinatorService.rejectReport(report.getReportId());
    }

    /**
     * Retrieves all maintenance reports in SUBMITTED status awaiting review.
     *
     * @return List of MaintenanceReport objects currently SUBMITTED
     */
    public List<MaintenanceReport> coordinatorGetAllSubmittedReports() {
        return coordinatorService.getAllSubmittedReports();
    }

    /**
     * Retrieves all maintenance reports in APPROVED status awaiting assignment.
     *
     * @return List of MaintenanceReport objects currently APPROVED
     */
    public List<MaintenanceReport> coordinatorGetAllApprovedReports() {
        return coordinatorService.getAllApprovedReports();
    }

    /**
     * Retrieves all maintenance reports currently in WORKING status.
     *
     * @return List of MaintenanceReport objects currently WORKING
     */
    public List<MaintenanceReport> coordinatorGetAllWorkingReports() {
        return coordinatorService.getAllWorkingReports();
    }

    /**
     * Retrieves all maintenance reports that have reached a final state (DONE or REJECTED).
     *
     * @return List of completed or rejected MaintenanceReport objects
     */
    public List<MaintenanceReport> coordinatorGetAllFinishedReports() {
        return coordinatorService.GetAllFinishedReports();
    }

    // ------------------------- Worker Functions -------------------------

    /**
     * Marks a worker's assignment as completed. If all workers complete their tasks, report status updates to DONE.
     *
     * @param user        Worker completing the assignment
     * @param assignment  Assignment to mark as done
     * @return true once the operation completes successfully
     */
    public boolean workerMarkAssignmentAsDone(User user, Assignment assignment) {
        return workerService.markAssignmentAsDone(
                assignment.getAssignmentId(), assignment.getReport().getReportId(), user.getUserId());
    }

    /**
     * Retrieves all in-progress assignments for a given worker.
     *
     * @param worker Worker whose assignments to fetch
     * @return List of Assignment objects in progress for the worker
     */
    public List<Assignment> workerGetOngoingAssignments(User worker) {
        return workerService.getOngoingAssignmentsByWorker(worker.getUserId());
    }

    /**
     * Retrieves all completed assignments for a given worker.
     *
     * @param worker Worker whose finished assignments to fetch
     * @return List of completed Assignment objects for the worker
     */
    public List<Assignment> workerGetFinishedAssignments(User worker) {
        return workerService.getFinishedAssignments(worker.getUserId());
    }

    // ------------------------ Citizen Functions ------------------------

    /**
     * Creates and submits a new maintenance report on behalf of a citizen.
     *
     * @param citizen    User reporting the issue
     * @param issueType  Category of the maintenance issue
     * @param description Detailed description of the issue
     * @param latitude   GPS latitude where the issue occurs
     * @param longitude  GPS longitude where the issue occurs
     * @return Generated report ID of the submitted report
     */
    public int citizenSubmitReport(User citizen,
                                   IssueType issueType,
                                   String description,
                                   double latitude,
                                   double longitude) {
        MaintenanceReport report = citizenService.createAReport(
                citizen, issueType, description, latitude, longitude);
        citizenService.submitReport(report);
        return report.getReportId();
    }

    /**
     * Submits an existing MaintenanceReport to the system.
     *
     * @param report Pre-built MaintenanceReport object
     * @return true if submission succeeds; false otherwise
     */
    public boolean citizenSubmitReport(MaintenanceReport report) {
        return citizenService.submitReport(report);
    }

    /**
     * Retrieves all maintenance reports submitted by a specific citizen.
     *
     * @param citizen User whose submitted reports to fetch
     * @return List of MaintenanceReport objects submitted by the citizen
     */
    public List<MaintenanceReport> citizenGetAllSubmittedReport(User citizen) {
        return citizenService.getAllSubmittedReports(citizen.getUserId());
    }

    /**
     * Retrieves the list of all registered workers available for assignment.
     *
     * @return List of User objects representing workers
     */
    public List<User> coordinatorGetAllWorker() {
        return coordinatorService.getAllWorker();
    }

    // ------------------------ General Utility ------------------------

    /**
     * Retrieves all reports in any ongoing status (excluding final states).
     *
     * @return List of MaintenanceReport objects currently ongoing
     */
    public List<MaintenanceReport> gerAllOngoingReport() {
        return generalService.getAllOngoingReport();
    }

    /**
     * Retrieves a User by their unique identifier.
     *
     * @param userId Integer user ID
     * @return User object or null if not found
     */
    public User gerUserById(int userId) {
        return generalService.gerUserById(userId);
    }

    /**
     * Retrieves an Assignment by its unique identifier.
     *
     * @param assignmentId Integer assignment ID
     * @return Assignment object or null if not found
     */
    public Assignment gerAssignmentById(int assignmentId) {
        return generalService.gerAssignmentById(assignmentId);
    }

    /**
     * Retrieves a MaintenanceReport by its unique identifier.
     *
     * @param reportId Integer report ID
     * @return MaintenanceReport object or null if not found
     */
    public MaintenanceReport gerReportById(int reportId) {
        return generalService.gerReportById(reportId);
    }

    /**
     * Injects a custom AppFacade instance for testing.
     *
     * @param facade AppFacade instance to use in place of the production singleton
     */
    public static void setInstance(AppFacade facade) {
        testInstance = facade;
    }

    /**
     * Retrieves all users known to the system.
     *
     * @return List of User objects
     */
    public List<User> getAllUsers() {
        return generalService.getAllUser();
    }

    /**
     * Sets the currently authenticated user in the application context.
     *
     * @param user User to set as currently logged-in
     */
    public void setCurrentLoginUser(User user) {
        generalService.setCurrentLoginUser(user);
    }

    /**
     * Retrieves the current authenticated user from the application context.
     *
     * @return User object representing the current session user
     */
    public User getCurrentLoginUser() {
        return generalService.getCurrentLoginUser();
    }

    /**
     * Starts background streaming of real-time data updates.
     */
    public void startStream() {
        generalService.startStream();
    }

    /**
     * Stops background streaming of real-time data updates.
     */
    public void stopStream() {
        generalService.stopStream();
    }

    // ------------------------ Chat Functions ------------------------

    /**
     * Initiates a new AI chat session with the given prompt.
     *
     * @param prompt Initial user message for the new chat session
     * @return ChatResponse containing AI-generated reply and session ID
     */
    public ChatResponse askFromNewChat(String prompt) {
        return chatService.newAsk(prompt);
    }

    /**
     * Sends a message to an existing AI chat session.
     *
     * @param sessionId Integer session identifier
     * @param prompt    User message to send in the existing session
     * @return ChatResponse containing AI-generated reply
     */
    public ChatResponse askFromExistChat(int sessionId, String prompt) {
        return chatService.ask(sessionId, prompt);
    }

    /**
     * Retrieves the list of all active chat session IDs.
     *
     * @return ArrayList of Integer session IDs
     */
    public ArrayList<Integer> getAllSessionId() {
        return chatService.getAllSessionId();
    }

    /**
     * Retrieves the chat history for a specific session.
     *
     * @param sessionId Integer session identifier
     * @return ArrayList of Strings representing the message history
     */
    public ArrayList<String> getChatHistoryBySessionId(int sessionId) {
        return chatService.getChatHistoryBySessionId(sessionId);
    }

    /**
     * Switch the chat model for a future conversation.
     *
     * @param modelName The name of target model
     */
    public void switchChatModel(String modelName){
        chatService.switchChatModel(modelName);
    }

    // ------------------------ Search Engine ------------------------

    /**
     * Searches maintenance reports based on provided criteria and returns matching results.
     * Criteria include date, issue type, latitude, and longitude.
     * @author Shengjie Liu
     * @param date      Filter by report date in ISO format (e.g., "2025-05-01")
     * @param issueType Filter by IssueType enum, or null to ignore
     * @param latitude  Filter by latitude, or null to ignore
     * @param longitude Filter by longitude, or null to ignore
     * @return List of MaintenanceReport matching the search criteria
     */
    public List<MaintenanceReport> searchReports(
            String date,
            IssueType issueType,
            Integer latitude,
            Integer longitude) {
        StringBuilder q = new StringBuilder();
        if (date != null && !date.isBlank()) {
            q.append("date=").append(date).append(" ");
        }
        if (issueType != null) {
            q.append("issuetype=").append(issueType.name()).append(" ");
        }
        if (latitude != null) {
            q.append("latitude=").append(latitude).append(" ");
        }
        if (longitude != null) {
            q.append("longitude=").append(longitude).append(" ");
        }
        return searchService.searchReports(q.toString().trim());
    }
}
