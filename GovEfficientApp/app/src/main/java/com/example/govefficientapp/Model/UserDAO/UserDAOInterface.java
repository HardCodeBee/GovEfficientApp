package com.example.govefficientapp.Model.UserDAO;

import android.content.Context;

import java.util.HashMap;
import java.util.List;

/**
 * Interface defining CRUD operations and lookup methods for {@link User} entities.
 * <p>
 * Implementations manage an underlying storage mechanism (in-memory, database, JSON asset, etc.)
 * and expose methods to add, retrieve, update, and delete users, as well as
 * lookup by email or role.
 * @author Boliang Liu
 */
public interface UserDAOInterface {

    /**
     * Inserts a new user into the data store.
     *
     * @param user the {@link User} to add
     */
    void addUser(User user);

    /**
     * Retrieves a user by their unique identifier.
     *
     * @param userId the ID of the user to retrieve
     * @return the matching {@link User}, or null if not found
     */
    User getUser(int userId);

    /**
     * Returns all users present in the data store.
     *
     * @return a {@link List} of all {@link User} objects
     */
    List<User> getAllUsers();

    /**
     * Updates an existing user record.
     * If the user does not exist, the behavior depends on the implementation.
     *
     * @param user the {@link User} to update
     */
    void updateUser(User user);

    /**
     * Removes a user from the data store by their ID.
     *
     * @param userId the ID of the user to delete
     */
    void deleteUser(int userId);

    /**
     * Loads initial user data from a JSON asset or other source.
     * <p>
     * Default implementation returns null; overriding classes should
     * provide JSON parsing logic if needed.
     *
     * @param context Android context for asset or resource access
     * @return a map of users keyed by ID, or null if unimplemented
     */
    default HashMap<Integer, User> loadUsersFromJSON(Context context) {
        return null;
    }

    /**
     * Retrieves a user by their email address.
     *
     * @param email the email to search for
     * @return the matching {@link User}, or null if none found
     */
    User getUserByEmail(String email);

    /**
     * Retrieves all users assigned the WORKER role.
     *
     * @return a {@link List} of worker {@link User} objects
     */
    List<User> getAllWorker();

    /**
     * Retrieves all users assigned the CITIZEN role.
     *
     * @return a {@link List} of citizen {@link User} objects
     */
    List<User> getAllCitizen();

    /**
     * Retrieves all users assigned the COORDINATOR role.
     *
     * @return a {@link List} of coordinator {@link User} objects
     */
    List<User> getAllCoordinator();

    /**
     * Alias for {@link #getUser(int)}, matches alternative naming convention.
     *
     * @param userId the ID of the user to retrieve
     * @return the matching {@link User}, or null if not found
     */
    User gerUserById(int userId);
}