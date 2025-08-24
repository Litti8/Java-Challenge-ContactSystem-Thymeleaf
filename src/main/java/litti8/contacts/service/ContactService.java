package litti8.contacts.service;

import litti8.contacts.model.Contact;
import litti8.contacts.repository.ContactRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ContactService implements IContactService{

    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    @Override
    public Contact getContactById(Integer contactId) {
        return contactRepository.findById(contactId).orElse(null);
    }

    @Override
    @Transactional
    public void saveContact(Contact contact) {
        contactRepository.save(contact);
    }

    @Override
    @Transactional
    public void deleteContact(Contact contact) {
        contactRepository.delete(contact);
    }
}
