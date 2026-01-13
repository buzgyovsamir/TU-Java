package exam3;

import java.io.Serializable;

public abstract class User implements Serializable {
    protected String username;
    protected String password;
    protected UserType type;

    public User(String u, String p, UserType t) {
        username = u;
        password = p;
        type = t;
    }

    public String getUsername() { return username; }
    public UserType getType() { return type; }

    public boolean checkPassword(String p) {
        return password.equals(p);
    }
}
