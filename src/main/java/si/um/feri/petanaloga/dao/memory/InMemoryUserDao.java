package si.um.feri.petanaloga.dao.memory;

import si.um.feri.petanaloga.dao.UserDao;
import si.um.feri.petanaloga.vao.User;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <p> Dao za uporabnika </p>
 *
 * Zajema zgolj vse uporabnike
 */
public class InMemoryUserDao implements UserDao {
    private final ConcurrentHashMap<Integer, User> storage = new ConcurrentHashMap<>();

    private InMemoryUserDao() {}

    private static class Holder {
        private static final InMemoryUserDao INSTANCE = new InMemoryUserDao();
    }

    public static InMemoryUserDao getInstance() { return Holder.INSTANCE; }

    /**
     * <p> Metoda za kreiranje uporabnika </p>
     *
     * @param user uporabnik
     */
    @Override
    public void createUser(User user) {
        if(storage.containsKey(user.getId())) {
            throw new IllegalStateException("User already exists");
        }

        storage.put(user.getId(), user);
    }

    /**
     * <p> Metoda za posodabljanje uporabnika </p>
     *
     * @param user uporabnik
     */
    @Override
    public void updateUser(User user) {
        if(!storage.containsKey(user.getId())) {
            throw new IllegalStateException("User doesn't exists");
        }

        storage.put(user.getId(), user);
    }

    /**
     * <p> Metoda za odstranitev uporabnika </p>
     *
     * @param userID id uporabnika
     */
    @Override
    public void deleteUser(int userID) {
        if(!storage.containsKey(userID)) {
            throw new IllegalStateException("User doesn't exists");
        }

        storage.remove(userID);
    }

    /**
     * <p> Metoda za pridobitev uporabnika glede na njegov ID </p>
     *
     * @param userID id uporabnika
     * @return uporabnika
     */
    @Override
    public User getUser(int userID) {
        if(storage.containsKey(userID)) {
            return storage.get(userID);
        }
        throw new IllegalStateException("User doesn't exists");
    }

    /**
     * @return seznam uporabnikov
     */
    @Override
    public ArrayList<User> getUsers() {
        if(storage.isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(storage.values());
    }
}
