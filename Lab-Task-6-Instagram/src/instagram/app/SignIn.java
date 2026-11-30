package instagram.app;

public class SignIn {
    private String username;
    private String password;

    public SignIn(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean login(String username, String password) {
        return this.username.equalsIgnoreCase(username) && this.password.equals(password);
    }
}
