/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dal;

import java.util.ArrayList;
import java.util.List;
import model.User;
import java.sql.*;

/**
 *
 * @author vinhung
 */
public class UserDao extends DBContext {

    private final String GET_USERS_SQL = "SELECT * FROM Users";
    private final String GET_USER_BY_ID = "SELECT * FROM Users where ID = ?";

    private final String ADD_USER_SQL = "INSERT INTO [dbo].[Users]\n"
            + "           ([FullName]\n"
            + "           ,[Gender]\n"
            + "           ,[DOB]\n"
            + "           ,[Email]\n"
            + "           ,[Phone])\n"
            + "     VALUES\n"
            + "           (?\n"
            + "           ,?\n"
            + "           ,?\n"
            + "           ,?\n"
            + "           ,?)";

    private final String REMOVE_USER_SQL = "DELETE FROM [dbo].[Users]\n"
            + "      WHERE ID = ?";

    private final String UPDATE_USER_SQL = "UPDATE [dbo].[Users]\n"
            + "   SET [FullName] = ?\n"
            + "      ,[Gender] = ?\n"
            + "      ,[DOB] = ?\n"
            + "      ,[Email] = ?\n"
            + "      ,[Phone] = ?\n"
            + " WHERE ID = ?";

    public List<User> getListUsers() {
        List<User> users = new ArrayList<>();
        try {
            PreparedStatement stm = c.prepareStatement(GET_USERS_SQL);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                User user = new User(rs.getInt("ID"),
                        rs.getString("FullName"),
                        rs.getString("Gender"),
                        rs.getString("DOB"),
                        rs.getString("Email"),
                        rs.getString("Phone"));
                users.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return users;
    }

    public void updateUser(User user) {

        try {
            PreparedStatement stm = c.prepareStatement(UPDATE_USER_SQL);
            stm.setString(1, user.getFullName());
            stm.setString(2, user.getGender());
            stm.setString(3, user.getDate());
            stm.setString(4, user.getEmail());
            stm.setString(5, user.getPhone());
            stm.setInt(6, user.getId());

            stm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    public void addUser(User user) {
        try {
            PreparedStatement stm = c.prepareStatement(ADD_USER_SQL);
            stm.setString(1, user.getFullName());
            stm.setString(2, user.getGender());
            stm.setString(3, user.getDate());

            stm.setString(4, user.getEmail());
            stm.setString(5, user.getPhone());

            stm.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean deleteUser(String userId) {
        try {
            PreparedStatement stm = c.prepareStatement(REMOVE_USER_SQL);
            stm.setString(1, userId);
            int n = stm.executeUpdate();
            if (n != 0) {
                return true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return false;
    }

    public User getUserById(String id) {

        try {
            PreparedStatement stm = c.prepareStatement(GET_USER_BY_ID);
            stm.setString(1, id);
            ResultSet rs = stm.executeQuery();
            if (rs.next()) {
                User user = new User(rs.getInt("ID"),
                        rs.getString("FullName"),
                        rs.getString("Gender"),
                        rs.getString("DOB"),
                        rs.getString("Email"),
                        rs.getString("Phone"));

                return user;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return null;
    }

    public static void main(String[] args) {
        UserDao dao = new UserDao();

        dao.addUser(new User("Nguyen Vinh Hung", "Male", "2006-10-10", "hah@gai.com", "091111111111"));
//        dao.deleteUser("3");
//dao.updateUser(user);
        for (User u : dao.getListUsers()) {
            System.out.println(u.toString());
        }
    }
}
