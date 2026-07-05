package com.example.govefficientapp.Model.UserDAO;

import android.content.Context;
import android.content.res.AssetManager;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

/**
 * Data Access Object for {@link User} entities.
 * <p>
 * Manages an in-memory map of users, supports CRUD operations, and initializes data from
 * a JSON asset file. Also provides lookup methods by email and role.
 * @author Boliang Liu
 */
public class UserDAO implements UserDAOInterface {

    /**
     * Internal map storing users keyed by their unique ID.
     */
    private HashMap<Integer, User> userMap = new HashMap<>();

    /**
     * Constructs a UserDAO and loads initial user data from the "user.json" asset.
     *
     * @param context Android context used to access application assets;
     *                if null, DAO starts with an empty map.
     */
    public UserDAO(Context context) {
        userMap = loadUsersFromJSON(context);
    }

    /**
     * Adds a new user to the DAO.
     *
     * @param user the {@link User} to add
     */
    @Override
    public void addUser(User user) {
        userMap.put(user.getUserId(), user);
    }

    /**
     * Retrieves a user by their unique ID.
     *
     * @param userId the ID of the user to retrieve
     * @return the User if found, or null otherwise
     */
    @Override
    public User getUser(int userId) {
        return userMap.get(userId);
    }

    /**
     * Returns all users currently stored.
     *
     * @return a List containing all {@link User} objects
     */
    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(userMap.values());
    }

    /**
     * Updates an existing user record. If the user does not exist, it is added.
     *
     * @param user the {@link User} to update
     */
    @Override
    public void updateUser(User user) {
        userMap.put(user.getUserId(), user);
    }

    /**
     * Deletes a user by their unique ID.
     *
     * @param userId the ID of the user to delete
     */
    @Override
    public void deleteUser(int userId) {
        userMap.remove(userId);
    }

    /**
     * Loads users from a JSON asset file named "user.json".
     *
     * @param context Android context for asset access
     * @return a map of users keyed by userId; empty if loading fails
     */
    public HashMap<Integer, User> loadUsersFromJSON(Context context) {
        HashMap<Integer, User> output = new HashMap<>();
        if (context == null) {
            return output;
        }
        try {
            AssetManager assetManager = context.getAssets();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(assetManager.open("user.json"))
            );

            Gson gson = new Gson();
            List<User> users = gson.fromJson(reader, new TypeToken<List<User>>() {}.getType());

            for (User user : users) {
                output.put(user.getUserId(), user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return output;
    }

    /**
     * Retrieves a user by their email address.
     *
     * @param email the email to search for
     * @return the matching User, or null if none found
     */
    @Override
    public User getUserByEmail(String email) {
        for (User user : userMap.values()) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }

    /**
     * Retrieves all users with the WORKER role.
     *
     * @return list of worker users
     */
    @Override
    public List<User> getAllWorker() {
        List<User> output = new ArrayList<>();
        for (User user : userMap.values()) {
            if (user.getRole() == UserRole.WORKER) {
                output.add(user);
            }
        }
        return output;
    }

    /**
     * Retrieves all users with the CITIZEN role.
     *
     * @return list of citizen users
     */
    @Override
    public List<User> getAllCitizen() {
        List<User> output = new ArrayList<>();
        for (User user : userMap.values()) {
            if (user.getRole() == UserRole.CITIZEN) {
                output.add(user);
            }
        }
        return output;
    }

    /**
     * Retrieves all users with the COORDINATOR role.
     *
     * @return list of coordinator users
     */
    @Override
    public List<User> getAllCoordinator() {
        List<User> output = new ArrayList<>();
        for (User user : userMap.values()) {
            if (user.getRole() == UserRole.COORDINATOR) {
                output.add(user);
            }
        }
        return output;
    }

    /**
     * Alias for {@link #getUser(int)} to match interface naming.
     *
     * @param userId the ID to search for
     * @return the User if found, or null otherwise
     */
    @Override
    public User gerUserById(int userId) {
        return userMap.get(userId);
    }
}
