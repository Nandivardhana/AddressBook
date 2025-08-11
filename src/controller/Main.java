package controller;

import model.ContactManager;
import view.AddressBookView;

public class Main {
    public static void main(String[] args) {
        ContactManager model = new ContactManager();
        AddressBookView view = new AddressBookView();
        AddressBookController controller = new AddressBookController(model, view);
        controller.run();
    }
}