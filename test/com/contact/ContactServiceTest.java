package com.contact;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    ContactService service = new ContactService();

    // ✅ TEST CREATE (ADD)
    @Test
    void testAddContact() {
        Contact c = new Contact(1, "Sanjay", "s@gmail.com", "12345");
        service.addContact(c);

        assertEquals(1, service.getAllContacts().size());
    }

    // ✅ TEST READ BY ID
    @Test
    void testGetContactById() {
        service.addContact(new Contact(1, "Sanjay", "s@gmail.com", "12345"));

        Contact result = service.getContactById(1);

        assertNotNull(result);
        assertEquals("Sanjay", result.getName());
    }

    // ✅ TEST UPDATE
    @Test
    void testUpdateContact() {
        service.addContact(new Contact(1, "Old", "old@mail.com", "111"));

        boolean updated = service.updateContact(1, "New", "new@mail.com", "222");

        assertTrue(updated);

        Contact updatedContact = service.getContactById(1);
        assertEquals("New", updatedContact.getName());
    }

    // ✅ TEST DELETE
    @Test
    void testDeleteContact() {
        service.addContact(new Contact(1, "A", "a@mail.com", "111"));

        boolean deleted = service.deleteContact(1);

        assertTrue(deleted);
        assertNull(service.getContactById(1));
    }
}