public class User {
    private String login;
    private String password;
    private boolean authenticated;

    public User(String login, String password) {
        this.login = login;
        this.password = password;
        this.authenticated = false;
    }

    public boolean authenticate(String inputLogin, String inputPassword) {
        authenticated = login.equals(inputLogin) && password.equals(inputPassword);
        return authenticated;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }
}