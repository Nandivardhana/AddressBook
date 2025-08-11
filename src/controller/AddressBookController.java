package controller;

import model.Contact;
import model.ContactManager;
import view.AddressBookView;

public class AddressBookController {
    private ContactManager manager;
    private AddressBookView view;

    public AddressBookController(ContactManager manager, AddressBookView view) {
        this.manager = manager;
        this.view = view;
    }

    public void run() {
        boolean running = true;
        while (running) {
            view.showMenu();
            String choice = view.getInput("");

            switch (choice) {
                case "1":
                    String name = view.getInput("Enter Name: ");
                    String phone = view.getInput("Enter Phone: ");
                    String email = view.getInput("Enter Email: ");
                    manager.addContact(new Contact(name, phone, email));
                    view.showMessage("Contact added.");
                    break;

                case "2":
                    name = view.getInput("Enter Name to Update: ");
                    Contact existing = manager.searchContact(name);
                    if (existing != null) {
                        phone = view.getInput("New Phone: ");
                        email = view.getInput("New Email: ");
                        manager.updateContact(name, new Contact(name, phone, email));
                        view.showMessage("Contact updated.");
                    } else {
                        view.showMessage("Contact not found.");
                    }
                    break;

                case "3":
                    name = view.getInput("Enter Name to Delete: ");
                    if (manager.deleteContact(name)) {
                        view.showMessage("Contact deleted.");
                    } else {
                        view.showMessage("Contact not found.");
                    }
                    break;

                case "4":
                    name = view.getInput("Enter Name to Search: ");
                    Contact contact = manager.searchContact(name);
                    if (contact != null) {
                        view.showMessage(contact.toString());
                    } else {
                        view.showMessage("Contact not found.");
                    }
                    break;

                case "5":
                    for (Contact c : manager.getAllContacts()) {
                        view.showMessage(c.toString());
                    }
                    break;

                case "6":
                    running = false;
                    break;

                default:
                    view.showMessage("Invalid option.");
            }
        }
    }
}