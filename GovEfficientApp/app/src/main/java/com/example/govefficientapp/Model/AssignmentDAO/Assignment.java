package com.example.govefficientapp.Model.AssignmentDAO;

import com.example.govefficientapp.Model.MaintenanceReportDAO.MaintenanceReport;

import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Represents an assignment that links a maintenance report to one or more workers.
 * Tracks instructions, per-worker status, and timestamps.
 * @author Boliang Liu
 */
public class Assignment {
    /** Unique identifier for this assignment. */
    private int assignmentId;

    /** The maintenance report associated with this assignment. */
    private MaintenanceReport report;

    /** User ID of the coordinator who created this assignment. */
    private int coordinatorId;

    /** List of worker user IDs assigned to this task. */
    private ArrayList<Integer> workerIdList;

    /** Status of the assignment for each worker, in parallel with workerIdList. */
    private ArrayList<AssignmentStatus> assignmentStatus;

    /** Detailed instructions to be followed by assigned workers. */
    private String instruction;

    /** Timestamp indicating when the assignment was created. */
    private LocalDateTime assignedAt;

    /**
     * Constructs a fully initialized Assignment.
     *
     * @param assignmentId      unique assignment identifier
     * @param report            the maintenance report this assignment is for
     * @param coordinatorId     the ID of the coordinator creating the assignment
     * @param workerIdList      list of worker IDs to assign
     * @param assignmentStatus  initial status entries for each worker
     * @param assignedAt        timestamp of when the assignment was created
     * @param instruction       instructions for the workers
     */
    public Assignment(int assignmentId,
                      MaintenanceReport report,
                      int coordinatorId,
                      ArrayList<Integer> workerIdList,
                      ArrayList<AssignmentStatus> assignmentStatus,
                      LocalDateTime assignedAt,
                      String instruction) {
        this.assignmentId = assignmentId;
        this.report = report;
        this.coordinatorId = coordinatorId;
        this.workerIdList = workerIdList;
        this.assignmentStatus = assignmentStatus;
        this.assignedAt = assignedAt;
        this.instruction = instruction;
    }

    /**
     * Default constructor.
     * Useful for frameworks that require a no-arg constructor (e.g., for deserialization).
     */
    public Assignment() {
    }

    // ----------------------------------------
    // Getters and Setters
    // ----------------------------------------

    /**
     * @return the unique assignment ID
     */
    public int getAssignmentId() {
        return assignmentId;
    }

    /**
     * @param assignmentId set a new ID for this assignment
     */
    public void setAssignmentId(int assignmentId) {
        this.assignmentId = assignmentId;
    }

    /**
     * @return the linked maintenance report
     */
    public MaintenanceReport getReport() {
        return report;
    }

    /**
     * @param report associate this assignment with the given report
     */
    public void setReport(MaintenanceReport report) {
        this.report = report;
    }

    /**
     * @return the coordinator’s user ID
     */
    public int getCoordinatorId() {
        return coordinatorId;
    }

    /**
     * @param coordinatorId set the coordinator’s user ID
     */
    public void setCoordinatorId(int coordinatorId) {
        this.coordinatorId = coordinatorId;
    }

    /**
     * @return list of worker IDs assigned
     */
    public ArrayList<Integer> getWorkerIdList() {
        return workerIdList;
    }

    /**
     * @return current status list for each worker
     */
    public ArrayList<AssignmentStatus> getAssignmentStatus() {
        return assignmentStatus;
    }

    /**
     * @return the instruction text for this assignment
     */
    public String getInstruction() {
        return instruction;
    }

    /**
     * @param instruction set or update the instructions for the workers
     */
    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }

    /**
     * @return the timestamp when this assignment was created
     */
    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    /**
     * @param assignedAt change the creation timestamp of the assignment
     */
    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }

    // ----------------------------------------
    // Status Management
    // ----------------------------------------

    /**
     * Updates the status for the worker at the specified index.
     *
     * @param index  zero-based position in the worker list
     * @param status new status to assign (e.g., IN_PROGRESS, DONE)
     * @throws IndexOutOfBoundsException if index is invalid
     */
    public void updateStatus(int index, AssignmentStatus status) {
        // Directly set the new status at the given index
        this.assignmentStatus.set(index, status);
    }

    /**
     * Appends a new status entry to the status list.
     * Useful for streaming or dynamic updates.
     *
     * @param status status to add
     */
    public void addStatus(AssignmentStatus status) {
        this.assignmentStatus.add(status);
    }

    /**
     * Sets the assignment status for a worker by their user ID.
     *
     * @param workerID         the ID of the worker whose status is being updated
     * @param newStatus        the status to set for that worker
     * @throws IllegalArgumentException if the workerID is not found in workerIdList
     */
    public void setAssignmentStatus(int workerID, AssignmentStatus newStatus) {
        int index = workerIdList.indexOf(workerID);
        if (index != -1) {
            this.assignmentStatus.set(index, newStatus);
        } else {
            // Explicit failure if the worker isn’t assigned here
            throw new IllegalArgumentException("Worker ID not found: " + workerID);
        }
    }

    // ----------------------------------------
    // Queries
    // ----------------------------------------

    /**
     * Checks whether every assigned worker has completed their task.
     *
     * @return true if all statuses are DONE; false otherwise
     */
    public boolean isDone() {
        for (AssignmentStatus status : assignmentStatus) {
            if (status != AssignmentStatus.DONE) {
                return false;
            }
        }
        return true;
    }

    /**
     * Retrieves the assignment status for a given worker ID.
     *
     * @param workerID the worker’s user ID
     * @return the AssignmentStatus for that worker
     * @throws IllegalArgumentException if the workerID is not found
     */
    public AssignmentStatus getAssignmentStatusByWorkerId(int workerID) {
        int index = workerIdList.indexOf(workerID);
        if (index != -1) {
            return assignmentStatus.get(index);
        } else {
            throw new IllegalArgumentException("Worker ID not found: " + workerID);
        }
    }
}
