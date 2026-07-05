package com.example.govefficientapp.Model.UserDAO;

/**
 * Enumerates the different roles that can be assigned to a {@link User} within the application.
 * <p>
 * Roles control access and functionality:
 * <ul>
 *   <li>{@link #CITIZEN}: Regular user with citizen permissions.</li>
 *   <li>{@link #WORKER}: User responsible for performing maintenance tasks.</li>
 *   <li>{@link #COORDINATOR}: User who oversees and coordinates tasks among workers.</li>
 * </ul>
 * @author Boliang Liu
 */
public enum UserRole {

    /**
     * Regular user with citizen-level privileges.
     */
    CITIZEN,

    /**
     * User tasked with executing maintenance or operational work.
     */
    WORKER,

    /**
     * User responsible for assigning and supervising workers.
     */
    COORDINATOR
}
