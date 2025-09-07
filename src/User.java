public class User {
    private String userName;
    private int age;
    private String password;
    private int weight;

    public User(String userName, int age, String password, int weight) {
        this.userName = userName;
        this.age = age;
        this.password = password;
        this.weight = weight;
    }

    public User() {

    }


    public String getUsername() {
        return userName;
    }

    public int getAge() {
        return age;
    }

    public String getPassword() {
        return password;
    }
    public int getWeight(){return weight;}

    public void setPassword(String newPassword) {
        this.password = newPassword;
    }
}
