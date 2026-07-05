package com.example.govefficientapp.Model;

import android.content.Context;

import com.example.govefficientapp.Model.ChatHistoryDAO.ChatHistoryDAO;
import com.example.govefficientapp.Model.ChatHistoryDAO.ChatHistoryDAOInterface;
import com.example.govefficientapp.Service.ChatService;
import com.example.govefficientapp.Utils.DataStreamManager;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentDAO;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentDAOInterface;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAO;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAOInterface;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserDAO;
import com.example.govefficientapp.Model.UserDAO.UserDAOInterface;
import com.example.govefficientapp.Model.SearchEngine.SearchEngine;
import com.example.govefficientapp.Service.CitizenService;
import com.example.govefficientapp.Service.CoordinatorService;
import com.example.govefficientapp.Service.GeneralService;
import com.example.govefficientapp.Service.SearchService;
import com.example.govefficientapp.Service.WorkerService;

/**
 * Singleton repository that centralizes access to all data access objects (DAOs),
 * service layers, and the data stream manager for the city maintenance app.
 * <p>
 * Provides thread-safe lazy initialization and dispatches calls
 * to DAOs and services throughout the application.
 * </p>
 * @author Boliang Liu
 */
public class DataRepository {
    /** Singleton instance, volatile to ensure visibility across threads. */
    private static volatile DataRepository instance;

    /** DAO interface for maintenance report operations (submit, query, state changes). */
    private final MaintenanceReportDAOInterface maintenanceReportDAOInterface;
    /** DAO interface for assignments (create, fetch, update). */
    private final AssignmentDAOInterface         assignmentDAO;
    /** DAO interface for user data (load, query user profiles). */
    private final UserDAOInterface               userDAOInterface;
    /** DAO interface for chat history (save, load sessions). */
    private final ChatHistoryDAOInterface        chatHistoryDAOInterface;
    /** Shared search engine built over maintenance report history. */
    private static SearchEngine                  searchEngine;

    /** Flag indicating whether real-time data streaming is enabled. */
    private boolean            dataStream = true;
    /** Service for advanced search operations. */
    private SearchService      searchService;
    /** Service providing citizen-specific endpoints. */
    private CitizenService     citizenService;
    /** Service for worker-related operations (assignment, updates). */
    private WorkerService      workerService;
    /** Service for coordinator-specific tasks (approve, assign). */
    private CoordinatorService coordinatorService;
    /** General-purpose service combining multiple DAOs and repository. */
    private GeneralService     generalService;
    /** Service handling chat logic and persistence. */
    private ChatService        chatService;
    /** Manager responsible for toggling and processing real-time data streams. */
    private DataStreamManager  dataStreamManager;
    /** Holds the currently logged-in user; null if no user logged in. */
    private User               currentLoginUser;

    /**
     * Private constructor to enforce singleton pattern.
     * Initializes DAOs, search engine, service layers, and data stream manager.
     *
     * @param context any Android Context to load assets and initialize managers
     */
    private DataRepository(Context context) {
        // Initialize DAOs
        maintenanceReportDAOInterface = new MaintenanceReportDAO(context);
        assignmentDAO                  = new AssignmentDAO(context);
        userDAOInterface               = new UserDAO(context);
        chatHistoryDAOInterface        = new ChatHistoryDAO();

        // Build search engine over historical maintenance reports
        searchEngine   = new SearchEngine(
                maintenanceReportDAOInterface.getMaintenanceReportHistoryMap()
        );
        searchService  = new SearchService(searchEngine);

        // Initialize domain-specific services
        citizenService = new CitizenService(maintenanceReportDAOInterface);
        workerService  = new WorkerService(
                maintenanceReportDAOInterface, assignmentDAO, searchService
        );
        coordinatorService = new CoordinatorService(
                maintenanceReportDAOInterface,
                assignmentDAO,
                userDAOInterface,
                searchService
        );

        // Chat and general orchestration services
        chatService       = new ChatService(chatHistoryDAOInterface, "OPENAI"); //By default we use chatGPT
        generalService    = new GeneralService(
                maintenanceReportDAOInterface,
                assignmentDAO,
                userDAOInterface,
                this
        );

        // Manager for enabling/disabling real-time updates
        dataStreamManager = new DataStreamManager(context, this);
    }

    /**
     * Returns the singleton DataRepository instance, creating it if necessary.
     * Uses double-checked locking for efficient, thread-safe initialization.
     *
     * @param context any Android Context (Activity, Service, etc.)
     * @return the singleton DataRepository
     */
    public static DataRepository getInstance(Context context) {
        if (instance == null) {
            synchronized (DataRepository.class) {
                if (instance == null) {
                    instance = new DataRepository(context.getApplicationContext());
                }
            }
        }
        return instance;
    }

    /** @return the Assignment DAO for creating and querying assignments */
    public AssignmentDAOInterface getAssignmentDAO() {
        return assignmentDAO;
    }

    /** @return the User DAO for loading and querying user data */
    public UserDAOInterface getUserDAO() {
        return userDAOInterface;
    }

    /** @return the Coordinator service for coordinator-only tasks */
    public CoordinatorService getCoordinatorService() {
        return coordinatorService;
    }

    /** @return the Worker service for assigning and managing work */
    public WorkerService getWorkerService() {
        return workerService;
    }

    /** @return the Citizen service for citizen-specific actions */
    public CitizenService getCitizenService() {
        return citizenService;
    }

    /** @return the Search service for advanced report searching */
    public SearchService getSearchService() {
        return searchService;
    }

    /** @return the MaintenanceReport DAO for submitting and updating reports */
    public MaintenanceReportDAOInterface getMaintenanceReportDAOInterface() {
        return maintenanceReportDAOInterface;
    }

    /** Alias for getUserDAO, returns the User DAO interface */
    public UserDAOInterface getUserDAOInterface() {
        return userDAOInterface;
    }

    /**
     * @return the shared SearchEngine instance underlying searchService
     */
    public static SearchEngine getSearchEngine() {
        return searchEngine;
    }

    /**
     * Sets the currently logged-in user for session tracking and permissions.
     *
     * @param currentLoginUser the User object representing the current user
     */
    public void setCurrentLoginUser(User currentLoginUser) {
        this.currentLoginUser = currentLoginUser;
    }

    /**
     * @return the User object of who is logged in, or null if none
     */
    public User getCurrentLoginUser() {
        return currentLoginUser;
    }

    /** @return the GeneralService which unifies cross-cutting operations */
    public GeneralService getGeneralService() {
        return generalService;
    }

    /**
     * @return the DataStreamManager responsible for data streaming toggles
     */
    public DataStreamManager getDataStreamManager() {
        return dataStreamManager;
    }

    /**
     * @return the ChatService for saving and loading chat history
     */
    public ChatService getChatService() {
        return chatService;
    }

    /**
     * Indicates whether real-time data streaming is currently enabled.
     *
     * @return true if streaming is on; false otherwise
     */
    public boolean isDataStream() {
        return dataStream;
    }

    /**
     * Enables or disables real-time data streaming across the app.
     *
     * @param dataStream true to enable streaming; false to disable
     */
    public void setDataStream(boolean dataStream) {
        this.dataStream = dataStream;
    }
}
