package com.example.govefficientapp.Model.AssignmentDAO;

/**
 * Enum representing the status of an assignment for a given worker.
 * <p>
 * Tracks whether a task is still in progress or has been completed.
 * @author Boliang Liu
 */
public enum AssignmentStatus {

    /**
     * Work on the assignment is currently ongoing.
     */
    IN_PROGRESS,

    /**
     * The assignment has been completed successfully.
     */
    DONE
}
