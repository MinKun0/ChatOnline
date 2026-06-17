package models;

import java.sql.Timestamp;

public class User {

    private String userID;
    private String username;
    private String fullname;
    private String passwordHash;
    private String email;
    private String phone;
    private String status;
    private String userRole;
    private Timestamp createdAt;
    private Timestamp lastLogin;

    public User() {
    }

    public User(String userID, String username, String fullname,
                String passwordHash, String email, String phone,
                String status, String userRole,
                Timestamp createdAt, Timestamp lastLogin) {

        this.userID = userID;
        this.username = username;
        this.fullname = fullname;
        this.passwordHash = passwordHash;
        this.email = email;
        this.phone = phone;
        this.status = status;
        this.userRole = userRole;
        this.createdAt = createdAt;
        this.lastLogin = lastLogin;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Timestamp lastLogin) {
        this.lastLogin = lastLogin;
    }

    @Override
    public String toString() {
        return username;
    }
    
}