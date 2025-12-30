package OopFundamentals;

public class Password {
    private String password;
    
    public void setPassword(String password) {
        if (password != null && !password.isEmpty() && password.length() >= 8) {
            this.password = password;
        }
    }
    
    public String getPassword() {
        return password;
    }
}