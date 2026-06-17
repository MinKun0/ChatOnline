package dao;

import utils.DBConnection;
import models.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // Đăng nhập
    public boolean login(String username, String password) {

        String sql =
            "SELECT * FROM Users WHERE Username=? AND PasswordHash=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    // Đăng ký
    public boolean register(User user) {

        String sql =
                "INSERT INTO Users(UserID, Username, Fullname, PasswordHash, Email, Phone) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, user.getUserID());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getFullname());
            ps.setString(4, user.getPasswordHash());
            ps.setString(5, user.getEmail());
            ps.setString(6, user.getPhone());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Tìm user theo username
    public User getUserByUsername(String username) {

        String sql =
                "SELECT * FROM Users WHERE Username = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                User user = new User();

                user.setUserID(rs.getString("UserID"));
                user.setUsername(rs.getString("Username"));
                user.setFullname(rs.getString("Fullname"));
                user.setPasswordHash(rs.getString("PasswordHash"));
                user.setEmail(rs.getString("Email"));
                user.setPhone(rs.getString("Phone"));
                user.setStatus(rs.getString("Status"));
                user.setUserRole(rs.getString("UserRole"));
                user.setCreatedAt(rs.getTimestamp("CreatedAt"));
                user.setLastLogin(rs.getTimestamp("LastLogin"));

                return user;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Lấy tất cả user
    public List<User> getAllUsers() {

        List<User> list = new ArrayList<>();

        String sql = "SELECT * FROM Users";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                User user = new User();

                user.setUserID(rs.getString("UserID"));
                user.setUsername(rs.getString("Username"));
                user.setFullname(rs.getString("Fullname"));
                user.setEmail(rs.getString("Email"));
                user.setStatus(rs.getString("Status"));

                list.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Kiểm tra username tồn tại
    public boolean existsUsername(String username) {

        String sql =
                "SELECT COUNT(*) FROM Users WHERE Username = ?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}