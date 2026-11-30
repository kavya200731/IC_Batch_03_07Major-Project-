
package model;

public class Admin extends User {

    public Admin(int userId, String userName) {
        super(userId, userName);
    }

    @Override
    public void displayRole() {
        System.out.println("Admin: " + userName);
        System.out.println("Role: Administrator");
    }
}
