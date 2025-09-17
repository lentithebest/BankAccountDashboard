package bankingAppProject.model;

public class Bank {
    private String name;
    private String address;

    public Bank(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }
}