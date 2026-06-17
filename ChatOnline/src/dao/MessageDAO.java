package dao;

import utils.DBConnection;
import models.Message;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MessageDAO {

    // Gửi tin nhắn cá nhân
    public boolean sendMessage(Message msg) {

    String sql =
        "INSERT INTO Messages "
      + "(MessageID, SenderID, ReceiverID, Content) "
      + "VALUES (?, ?, ?, ?)";
        try(
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ){
            
            ps.setString(1, msg.getMessageID());
            ps.setString(2, msg.getSenderID());
            ps.setString(3, msg.getReceiverID());
            ps.setString(4, msg.getContent());

            return ps.executeUpdate() > 0;

        } catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }

    // Lấy lịch sử chat giữa 2 người
    public List<Message> getMessagesBetweenUsers(
            String user1,
            String user2) {
        List<Message> list =
                new ArrayList<>();
        String sql =
            "SELECT * FROM Messages "
          + "WHERE (SenderID=? AND ReceiverID=?) "
          + "OR (SenderID=? AND ReceiverID=?) "
          + "ORDER BY SentAt";
        try(
            Connection con =
                    DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql)
        ){
            ps.setString(1, user1);
            ps.setString(2, user2);
            ps.setString(3, user2);
            ps.setString(4, user1);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Message msg =
                        new Message();
                msg.setSenderID(
                        rs.getString("SenderID")
                );
                msg.setReceiverID(
                        rs.getString("ReceiverID")
                );
                msg.setContent(
                        rs.getString("Content")
                );
                list.add(msg);
            }
        } catch(Exception e){
            e.printStackTrace();
        }
        return list;
    }

    // Tin nhắn nhóm
    public List<Message> getGroupMessages(String groupID) {

        List<Message> list = new ArrayList<>();

        String sql =
            "SELECT * FROM Messages " +
            "WHERE GroupID=? " +
            "ORDER BY SentAt ASC";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, groupID);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Message msg = new Message();

                msg.setMessageID(rs.getString("MessageID"));
                msg.setSenderID(rs.getString("SenderID"));
                msg.setGroupID(rs.getString("GroupID"));
                msg.setContent(rs.getString("Content"));
                msg.setSentAt(rs.getTimestamp("SentAt"));

                list.add(msg);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Đánh dấu đã xem
    public boolean markAsSeen(String messageID) {

        String sql =
            "UPDATE Messages SET Status='Seen' " +
            "WHERE MessageID=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, messageID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}