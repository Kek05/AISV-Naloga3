package si.um.feri.petanaloga.service;

import si.um.feri.petanaloga.dao.UserDao;
import si.um.feri.petanaloga.dao.exceptions.ResourceNotFoundException;
import si.um.feri.petanaloga.service.validator.UserValidator;
import si.um.feri.petanaloga.vao.User;

public class UserService {
    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public void createUser(User user) {
        UserValidator.validatorUser(user);
        userDao.createUser(user);
    }

    public void updateUser(User user) {
        UserValidator.validatorUser(user);
        userDao.updateUser(user);
    }

    public void deleteUser(int userID) {
        userDao.deleteUser(userID);
    }

    public User getUser(int userID) {
        return userDao.getUser(userID);
    }

    public User getUserByEmail(String email) {
        for (User user : userDao.getUsers()) {
            if(user.getEmail().equals(email)){
                return user;
            }
        }
        throw new ResourceNotFoundException("User not found");
    }
}
