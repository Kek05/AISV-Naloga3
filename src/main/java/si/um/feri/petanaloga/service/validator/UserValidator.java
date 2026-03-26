package si.um.feri.petanaloga.service.validator;

import si.um.feri.petanaloga.vao.User;

public class UserValidator {
    public static void validatorUser(User user){
        if(user == null){
            throw new IllegalArgumentException("User cannot be null");
        }
        if(user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        if(user.getName() == null || user.getName().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
    }
}
