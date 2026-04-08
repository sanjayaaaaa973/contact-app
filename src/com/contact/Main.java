package com.contact;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ContactService service = new ContactService();

        while (true) {
            System.out.println("\n1.Add 2.View 3.Search 4.Update 5.Delete 6.Exit");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    service.addContact(new Contact(id, name, email, phone));
                    System.out.println("Contact Added");
                    break;

                case 2:
                    for (Contact c : service.getAllContacts()) {
                        System.out.println(c);
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    Contact c = service.getContactById(sc.nextInt());
                    System.out.println(c != null ? c : "Not Found");
                    break;

                case 4:
                    System.out.print("ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String uname = sc.nextLine();

                    System.out.print("New Email: ");
                    String uemail = sc.nextLine();

                    System.out.print("New Phone: ");
                    String uphone = sc.nextLine();

                    System.out.println(service.updateContact(uid, uname, uemail, uphone) ? "Updated" : "Not Found");
                    break;

                case 5:
                    System.out.print("ID: ");
                    System.out.println(service.deleteContact(sc.nextInt()) ? "Deleted" : "Not Found");
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}