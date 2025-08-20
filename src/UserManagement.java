import java.util.HashMap;

public class UserManagement {
    private class User {
        @SuppressWarnings("unused")
        String username;
        String password;
        @SuppressWarnings("unused")
        String email;
        @SuppressWarnings("unused")
        String noHp;

        User(String nama, String username, String password, String email, String noHp) {
            this.username = username;
            this.password = password;
            this.email = email;
            this.noHp = noHp;
        }
    }

    private HashMap<String, User> users = new HashMap<>(); 

    public boolean login(String username, String password) {
        return users.containsKey(username) && users.get(username).password.equals(password);
    }

    public boolean register(String nama, String username, String password, String email, String noHp) {
        if (users.containsKey(username)) {
            System.out.println("Username sudah digunakan.");
            return false;
        }
        users.put(username, new User(nama, username, password, email, noHp));
        return true;
    }
}