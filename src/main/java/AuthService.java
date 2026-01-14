import java.util.*;

public class AuthService {

    public static User login(Scanner sc) {
        System.out.print("Enter username: ");
        String u = sc.nextLine();
        System.out.print("Enter password: ");
        String p = sc.nextLine();

        for(User user : FileService.loadUsers()) {
            if(user.username.equals(u) && user.password.equals(p)) {
                return user;
            }
        }
        return null;
    }
}
