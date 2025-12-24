package mylibrary.model;

public class User {
    private int userId;
    private String username;
    private String password;
    private int userType; // 1 = admin, 2 = user

    public User(int userId, String username, String password, int userType) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.userType = userType;
    }

    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getUserType() { return userType; }
}