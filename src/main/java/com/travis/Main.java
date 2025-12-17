package com.travis;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Controller controller = new Controller();

        while (true) {
            System.out.println("\n==== USER MANAGEMENT ====");
            System.out.println("1. Add User");
            System.out.println("2. View All Users");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter user name");
                    String name = scanner.nextLine();

                    System.out.println("Enter user email");
                    String email = scanner.nextLine();

                    controller.addUser(new User(name, email));
                }

                case 2 -> {
                    List<User> users = controller.getUsers();
                    System.out.println("\n=== USERS ===");
                    for (User u : users) {
                        System.out.println(u.getId() + " | " + u.getName() + " | " + u.getEmail());
                    }
                }

                case 3 -> {
                    System.out.print("Enter ID to update: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    System.out.print("New name: ");
                    String name = scanner.nextLine();

                    System.out.print("New email: ");
                    String email = scanner.nextLine();

                    controller.updateUser(new User(id, name, email));

                }

                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    controller.deleteUser(id);
                }

                case 5 -> {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                }
                     
                default -> System.out.println("Invalid Choice!!");
            }
        }
    }
}