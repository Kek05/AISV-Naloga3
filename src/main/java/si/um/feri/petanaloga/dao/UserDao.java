package si.um.feri.petanaloga.dao;

import si.um.feri.petanaloga.vao.User;

import java.util.ArrayList;

public interface UserDao {
    void createUser(User user);
    void updateUser(User user);
    void deleteUser(int userID);
    User getUser(int userID);
    ArrayList<User> getUsers();
}
