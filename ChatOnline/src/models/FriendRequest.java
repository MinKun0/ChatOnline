package model;

import java.sql.Timestamp;

public class FriendRequest {

    private String requestID;
    private String fromUserID;
    private String toUserID;
    private String status;
    private Timestamp sentAt;

    public FriendRequest() {
    }

    public FriendRequest(String requestID,
                         String fromUserID,
                         String toUserID,
                         String status,
                         Timestamp sentAt) {

        this.requestID = requestID;
        this.fromUserID = fromUserID;
        this.toUserID = toUserID;
        this.status = status;
        this.sentAt = sentAt;
    }

    public String getRequestID() {
        return requestID;
    }

    public void setRequestID(String requestID) {
        this.requestID = requestID;
    }

    public String getFromUserID() {
        return fromUserID;
    }

    public void setFromUserID(String fromUserID) {
        this.fromUserID = fromUserID;
    }

    public String getToUserID() {
        return toUserID;
    }

    public void setToUserID(String toUserID) {
        this.toUserID = toUserID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getSentAt() {
        return sentAt;
    }

    public void setSentAt(Timestamp sentAt) {
        this.sentAt = sentAt;
    }
}