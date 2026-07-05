package com.example.govefficientapp.Model.UserDAO;

import java.io.Serializable;

/**
 * Represents a user in the system, holding personal and authentication details.
 * <p>
 * Implements {@link Serializable} to allow user objects to be serialized,
 * and {@link com.example.govefficientapp.View.Coordinator.MultiSelectPopupMenu.SelectableItem}
 * to provide a label for UI multi-select components.
 * @author Boliang Liu
 */
public class User implements Serializable,
        com.example.govefficientapp.View.Coordinator.MultiSelectPopupMenu.SelectableItem {

    /** Unique identifier for this user. */
    private int userId;

    /** Full name of the user. */
    private String name;

    /** Email address of the user. */
    private String email;

    /** Role assigned to the user (e.g., ADMIN, CITIZEN). */
    private UserRole role;

    /** Contact phone number for the user. */
    private String phoneNumber;

    /** Encrypted password for authenticating the user. */
    private String password;

    /**
     * Constructs a new User with the specified details.
     *
     * @param userId      the unique identifier for the user
     * @param name        the full name of the user
     * @param email       the email address of the user
     * @param role        the role assigned to the user
     * @param phoneNumber the contact phone number of the user
     * @param password    the account password for the user
     */
    public User(int userId,
                String name,
                String email,
                UserRole role,
                String phoneNumber,
                String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    public User() {

    }

    /**
     * Returns the unique identifier of this user.
     *
     * @return the userId
     */
    public int getUserId() {
        return userId;
    }

    /**
     * Sets the unique identifier for this user.
     *
     * @param userId the new userId to set
     */
    public void setUserId(int userId) {
        this.userId = userId;
    }

    /**
     * Returns the full name of the user.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the full name of the user.
     *
     * @param name the new full name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the email address of the user.
     *
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address of the user.
     *
     * @param email the new email address to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns the role assigned to the user.
     *
     * @return the role
     */
    public UserRole getRole() {
        return role;
    }

    /**
     * Sets the role for the user.
     *
     * @param role the new {@link UserRole} to assign
     */
    public void setRole(UserRole role) {
        this.role = role;
    }

    /**
     * Returns the contact phone number of the user.
     *
     * @return the phoneNumber
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the contact phone number for the user.
     *
     * @param phoneNumber the new phoneNumber to set
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Returns the password for the user's account.
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password for the user's account.
     *
     * @param password the new password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Generates a string representation of the User, excluding sensitive information like password.
     *
     * @return a string containing userId, name, email, role, and phone number
     */
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }

    /**
     * Provides the display label for UI components that support selection.
     *
     * @return the name of the user
     */
    @Override
    public String getLabel() {
        return getName();
    }
}
