package models;

import java.sql.Timestamp;

public class Group {

    private String groupID;
    private String groupName;
    private String createdBy;
    private Timestamp createdAt;

    public Group() {
    }

    public Group(String groupID,
                 String groupName,
                 String createdBy,
                 Timestamp createdAt) {

        this.groupID = groupID;
        this.groupName = groupName;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    public String getGroupID() {
        return groupID;
    }

    public void setGroupID(String groupID) {
        this.groupID = groupID;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return groupName;
    }
}