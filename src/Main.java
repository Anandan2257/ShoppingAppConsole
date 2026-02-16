import com.shop.controller.*;
import com.shop.util.Session;

import java.util.Scanner;
import com.shop.model.User;
import com.shop.menu.*;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        AuthController auth = new AuthController();

        while (true) {

            if (Session.getUser() == null) {

                System.out.println("""
                        1. Login
                        2. Sign Up
                        3. Exit
                        """);

                System.out.print("Choose an option: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> auth.login();
                    case 2 -> auth.signup();
                    case 3 -> System.exit(0);
                }

            } else {

                User user = Session.getUser();

                if ("admin".equals(user.getRole()) && user.getEmail().equals("admin@gmail.com")) {
                    AdminMenu.showAdminMenu();
                } else {
                    UserMenu.showUserMenu();
                }
            }
        }
    }
}

