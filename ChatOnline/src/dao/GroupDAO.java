package dao;

import utils.DBConnection;
import models.Group;
import models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GroupDAO {

    // Tạo nhóm
    public boolean createGroup(String groupName,String createdBy) {

        String groupID =
                UUID.randomUUID()
                        .toString()
                        .substring(0, 20);

        String sql =
                "INSERT INTO Groups " +
                "(GroupID, GroupName, CreatedBy) " +
                "VALUES (?, ?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, groupID);
            ps.setString(2, groupName);
            ps.setString(3, createdBy);

            int result = ps.executeUpdate();

            if (result > 0) {

                addMember(groupID, createdBy);

                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Thêm thành viên vào nhóm
    public boolean addMember(String groupID,
                             String userID) {

        String sql =
                "INSERT INTO GroupMembers " +
                "(GroupID, UserID) " +
                "VALUES (?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, groupID);
            ps.setString(2, userID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Danh sách nhóm của user
    public List<Group> getGroupsByUser(
            String userID) {

        List<Group> list =
                new ArrayList<>();

        String sql =
                "SELECT g.* " +
                "FROM Groups g " +
                "INNER JOIN GroupMembers gm " +
                "ON g.GroupID = gm.GroupID " +
                "WHERE gm.UserID = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, userID);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                Group group =
                        new Group();

                group.setGroupID(
                        rs.getString("GroupID"));

                group.setGroupName(
                        rs.getString("GroupName"));

                group.setCreatedBy(
                        rs.getString("CreatedBy"));

                group.setCreatedAt(
                        rs.getTimestamp("CreatedAt"));

                list.add(group);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Danh sách thành viên nhóm
    public List<User> getGroupMembers(
            String groupID) {

        List<User> list =
                new ArrayList<>();

        String sql =
                "SELECT u.* " +
                "FROM Users u " +
                "INNER JOIN GroupMembers gm " +
                "ON u.UserID = gm.UserID " +
                "WHERE gm.GroupID = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, groupID);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                User user =
                        new User();

                user.setUserID(
                        rs.getString("UserID"));

                user.setUsername(
                        rs.getString("Username"));

                user.setFullname(
                        rs.getString("Fullname"));

                list.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Xóa thành viên khỏi nhóm
    public boolean removeMember(
            String groupID,
            String userID) {

        String sql =
                "DELETE FROM GroupMembers " +
                "WHERE GroupID=? AND UserID=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setString(1, groupID);
            ps.setString(2, userID);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}