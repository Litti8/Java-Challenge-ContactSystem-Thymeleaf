package litti8.contacts.controller;

import litti8.contacts.model.Contact;
import litti8.contacts.service.ContactService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ContactController {

    private final Logger logger =
            LoggerFactory.getLogger(ContactController.class);

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/")
    public String index(ModelMap modelMap){

        List<Contact> contacts = contactService.getAllContacts();
        contacts.forEach((contact) -> logger.info(contact.toString()));
        modelMap.put("contacts", contacts);
        return "index"; // html extension is added by Thymeleaf
    }

    @GetMapping("/addContact")
    public String displayAddContactPage(){
        return "addContact";
    }

    @PostMapping("/addContact")
    public String addContact(@ModelAttribute("contactForm") Contact contact){
        logger.info("Received contact: {}", contact);
        contactService.saveContact(contact);
        return "redirect:/"; // redirect to the home page
    }

    @GetMapping("/editContact/{id}")
    public String displayEditContactPage(@PathVariable(value="id") int contactId, ModelMap modelMap){
        Contact contact = contactService.getContactById(contactId);
        logger.info("Contact required to edit : {}", contact);
        modelMap.put("contact", contact);
        return "editContact";
    }

    @PostMapping("/editContact")
    public String editContact(@ModelAttribute("contact") Contact contact){

        logger.info("Received contact to edit: {}", contact);
        contactService.saveContact(contact);
        return "redirect:/"; // redirect to the home page
    }

    @GetMapping("/deleteContact/{id}")
    public String deleteContact(@PathVariable(value="id") int contactId) {

        Contact contactToDelete = contactService.getContactById(contactId);
        logger.info("Contact required to delete : {}", contactToDelete);
        contactService.deleteContact(contactToDelete);
        return "redirect:/"; // redirect to the home page
    }
}
