package com.contact;

import java.util.ArrayList;
import java.util.List;

public class ContactService {

    private List<Contact> contacts = new ArrayList<>();

    // CREATE
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    // READ ALL
    public List<Contact> getAllContacts() {
        return contacts;
    }

    // READ BY ID
    public Contact getContactById(int id) {
        for (Contact c : contacts) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    // UPDATE
    public boolean updateContact(int id, String name, String email, String phone) {
        Contact c = getContactById(id);
        if (c != null) {
            c.setName(name);
            c.setEmail(email);
            c.setPhone(phone);
            return true;
        }
        return false;
    }

    // DELETE
    public boolean deleteContact(int id) {
        Contact c = getContactById(id);
        if (c != null) {
            contacts.remove(c);
            return true;
        }
        return false;
    }
}