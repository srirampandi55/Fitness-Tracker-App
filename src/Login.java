public class Login {
    private String userName;
    private String password;

    Login(String userName,String Password){
        this.userName = userName;
        this.password = Password;
    }
    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

}
