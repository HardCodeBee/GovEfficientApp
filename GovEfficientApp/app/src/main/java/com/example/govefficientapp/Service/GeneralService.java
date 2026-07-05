package com.example.govefficientapp.Service;

import com.example.govefficientapp.Model.AssignmentDAO.Assignment;
import com.example.govefficientapp.Model.AssignmentDAO.AssignmentDAOInterface;
import com.example.govefficientapp.Model.DataRepository;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;
import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReportDAOInterface;
import com.example.govefficientapp.Model.UserDAO.User;
import com.example.govefficientapp.Model.UserDAO.UserDAOInterface;

import java.util.List;

/**
 * GeneralService provides cross-cutting operations across users, assignments,
 * and maintenance reports, delegating to DAO layers and DataRepository.
 * <p>
 * Enables retrieval and persistence of entities, management of current login
 * context, and control of data streaming lifecycle.
 * @author Boliang Liu
 */
public class GeneralService {
    /** DAO for managing maintenance report persistence and status transitions */
    private final MaintenanceReportDAOInterface maintenanceReportDAOInterface;
    /** DAO for creating and retrieving assignment entities */
    private final AssignmentDAOInterface assignmentDAO;
    /** DAO for retrieving and managing user entities */
    private final UserDAOInterface userDAO;
    /** Central repository for shared data and streaming control */
    private final DataRepository dataRepository;

    /**
     * Constructs a GeneralService with required DAO interfaces and repository.
     *
     * @param maintenanceReportDAOInterface DAO for maintenance report operations
     * @param assignmentDAO                 DAO for assignment operations
     * @param userDAO                       DAO for user operations
     * @param dataRepository                repository for shared data and streams
     */
    public GeneralService(MaintenanceReportDAOInterface maintenanceReportDAOInterface,
                          AssignmentDAOInterface assignmentDAO,
                          UserDAOInterface userDAO,
                          DataRepository dataRepository) {
        this.maintenanceReportDAOInterface = maintenanceReportDAOInterface;
        this.assignmentDAO = assignmentDAO;
        this.userDAO = userDAO;
        this.dataRepository = dataRepository;
    }

    public List<MaintenanceReport> getAllOngoingReport() {
        return maintenanceReportDAOInterface.getAllOngoingReport();
    }

    /**
     * Sets the current logged-in user in the repository context.
     *
     * @param user User to mark as currently logged in
     */
    public void setCurrentLoginUser(User user) {
        dataRepository.setCurrentLoginUser(user);
    }

    /**
     * Retrieves the current logged-in user from the repository.
     *
     * @return User instance representing the current login, or null if none set
     */
    public User getCurrentLoginUser() {
        return dataRepository.getCurrentLoginUser();
    }

    /**
     * Fetches all registered users from the user DAO.
     *
     * @return List of User entities in the system
     */
    public List<User> getAllUser() {
        return userDAO.getAllUsers();
    }

    /**
     * Retrieves a user by their unique identifier.
     *
     * @param userId identifier of the user to fetch
     * @return User entity matching the ID, or null if not found
     */
    public User gerUserById(int userId) {
        return userDAO.gerUserById(userId);
    }

    /**
     * Retrieves an assignment by its unique identifier.
     *
     * @param assignmentId identifier of the assignment to fetch
     * @return Assignment entity matching the ID, or null if not found
     */
    public Assignment gerAssignmentById(int assignmentId) {
        return assignmentDAO.getAssignmentByAssignmentID(assignmentId);
    }

    /**
     * Retrieves a maintenance report by its unique identifier.
     *
     * @param reportId identifier of the report to fetch
     * @return MaintenanceReport entity matching the ID, or null if not found
     */
    public MaintenanceReport gerReportById(int reportId) {
        return maintenanceReportDAOInterface.getReport(reportId);
    }

    /**
     * Starts the data streaming process via the DataRepository's manager.
     */
    public void startStream() {
        dataRepository.getDataStreamManager().start();
    }

    /**
     * Stops the data streaming process via the DataRepository's manager.
     */
    public void stopStream() {
        dataRepository.getDataStreamManager().stop();
    }


}