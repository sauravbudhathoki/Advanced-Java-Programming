package jdbccontact;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ContactDAO dao = new ContactDAO();

        while (true) {

            System.out.println("\n==== CONTACT MENU ====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Mobile: ");
                    String mobile = sc.nextLine();

                    dao.addContact(new Contact(name, email, mobile));
                    break;

                case 2:
                    dao.getContacts();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String n = sc.nextLine();

                    System.out.print("Email: ");
                    String e = sc.nextLine();

                    System.out.print("Mobile: ");
                    String m = sc.nextLine();

                    dao.updateContact(uid, new Contact(n, e, m));
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    dao.deleteContact(id);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}