package models;

import java.sql.Timestamp;

public class Message {

    private String messageID;
    private String senderID;
    private String receiverID;
    private String groupID;
    private String content;
    private String messageType;
    private Timestamp sentAt;
    private String status;

    public Message() {
    }

    public Message(String messageID, String senderID,
                   String receiverID, String groupID,
                   String content, String messageType,
                   Timestamp sentAt, String status) {

        this.messageID = messageID;
        this.senderID = senderID;
        this.receiverID = receiverID;
        this.groupID = groupID;
        this.content = content;
        this.messageType = messageType;
        this.sentAt = sentAt;
        this.status = status;
    }

    public String getMessageID() {
        return messageID;
    }

    public void setMessageID(String messageID) {
        this.messageID = messageID;
    }

    public String getSenderID() {
        return senderID;
    }

    public void setSenderID(String senderID) {
        this.senderID = senderID;
    }

    public String getReceiverID() {
        return receiverID;
    }

    public void setReceiverID(String receiverID) {
        this.receiverID = receiverID;
    }

    public String getGroupID() {
        return groupID;
    }

    public void setGroupID(String groupID) {
        this.groupID = groupID;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public Timestamp getSentAt() {
        return sentAt;
    }

    public void setSentAt(Timestamp sentAt) {
        this.sentAt = sentAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}