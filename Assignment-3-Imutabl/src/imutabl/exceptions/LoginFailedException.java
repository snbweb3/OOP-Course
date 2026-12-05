package imutabl.exceptions;

public class LoginFailedException extends Exception {
    private String username;

    public LoginFailedException() {
        super("Sign in failed");
        username = "";
    }

    public LoginFailedException(String username, String message) {
        super(message);
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
