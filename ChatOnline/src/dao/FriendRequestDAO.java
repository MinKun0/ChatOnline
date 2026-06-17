package dao;

import utils.DBConnection;
import models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FriendRequestDAO {

    // Gửi lời mời kết bạn
    public boolean sendRequest(String fromUserID,
                               String toUserID) {

        String sql =
            "INSERT INTO FriendRequests " +
            "(RequestID, FromUserID, ToUserID, Status) " +
            "VALUES (?, ?, ?, 'pending')";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, UUID.randomUUID().toString());
            ps.setString(2, fromUserID);
            ps.setString(3, toUserID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Chấp nhận lời mời
    public boolean acceptRequest(String requestID) {

        String sql =
            "UPDATE FriendRequests " +
            "SET Status='accepted' " +
            "WHERE RequestID=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, requestID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Từ chối lời mời
    public boolean rejectRequest(String requestID) {

        String sql =
            "UPDATE FriendRequests " +
            "SET Status='rejected' " +
            "WHERE RequestID=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, requestID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Lấy danh sách bạn bè
    public List<User> getFriendList(String userID) {

        List<User> list = new ArrayList<>();

        String sql =
            "SELECT DISTINCT u.* " +
            "FROM Users u " +
            "WHERE u.UserID IN ( " +
            "SELECT FromUserID FROM FriendRequests " +
            "WHERE ToUserID=? AND Status='accepted' " +
            "UNION " +
            "SELECT ToUserID FROM FriendRequests " +
            "WHERE FromUserID=? AND Status='accepted' )";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, userID);
            ps.setString(2, userID);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User user = new User();

                user.setUserID(rs.getString("UserID"));
                user.setUsername(rs.getString("Username"));
                user.setFullname(rs.getString("Fullname"));
                user.setStatus(rs.getString("Status"));

                list.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Lấy lời mời đang chờ
    public List<String> getPendingRequests(String userID) {

        List<String> list = new ArrayList<>();

        String sql =
            "SELECT u.Username " +
            "FROM FriendRequests fr " +
            "JOIN Users u ON fr.FromUserID = u.UserID " +
            "WHERE fr.ToUserID=? " +
            "AND fr.Status='pending'";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, userID);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("Username"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
}

