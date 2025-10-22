
import chat.users;

package chat;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        int genid = 0;

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("2.Login");
            System.out.println("1.register");
            System.out.println("3.exit");
            int op = sc.nextInt();
            switch (op) {
                case 1:
                    System.out.println("enter the username");
                    String name = sc.nextLine();
                    System.out.println("enter the password");
                    int ln = sc.nextInt();

                case 2:
                    System.out.println("Enter the username");
                    int id = sc.nextInt();
                    System.out.println("enter the password");
                    int pas = sc.nextInt();

            }
        }
    }
