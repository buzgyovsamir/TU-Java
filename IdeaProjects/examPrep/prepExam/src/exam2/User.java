package exam2;

import java.io.Serializable;
import java.util.Objects;

public abstract class User implements Serializable {
    private String username;
    protected String password;

    public User(String username, String password){
        this.username = username;
        this.password = password;
    }

    public abstract UserType getUserType();

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) throws Exception {
        this.password = password;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }


}
