package models;

import java.sql.Timestamp;

public class GroupMember {

    private String groupID;
    private String userID;
    private Timestamp joinedAt;

    public GroupMember() {
    }

    public GroupMember(String groupID,
                       String userID,
                       Timestamp joinedAt) {
        this.groupID = groupID;
        this.userID = userID;
        this.joinedAt = joinedAt;
    }

    public String getGroupID() {
        return groupID;
    }

    public void setGroupID(String groupID) {
        this.groupID = groupID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public Timestamp getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(Timestamp joinedAt) {
        this.joinedAt = joinedAt;
    }
}