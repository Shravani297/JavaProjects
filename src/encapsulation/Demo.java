package encapsulation;

class Parent {
    private String name;
    private String username;
    private String password;

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}


class Demo extends Parent {
    Demo() {
        super.setName("");
        super.setUsername("shravani");
        super.setPassword("2907");
        show();
    }

    void show() {
        System.out.println("Name: " + super.getName());
        System.out.println("Username: " + super.getUsername());
        System.out.println("Password: " + super.getPassword());
    }

    public static void main(String[] args)
    {
        Demo demo = new Demo();
    }
}