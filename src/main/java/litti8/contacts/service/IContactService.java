package litti8.contacts.service;

import litti8.contacts.model.Contact;

import java.util.List;

public interface IContactService {

    public List<Contact> getAllContacts();

    public Contact getContactById(Integer contactId);

    public void saveContact(Contact contact);

    public void deleteContact(Contact contact);
}
