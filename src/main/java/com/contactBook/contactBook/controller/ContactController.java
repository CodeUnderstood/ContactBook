package com.contactBook.contactBook.controller;

import com.contactBook.contactBook.entity.Contact;
import com.contactBook.contactBook.repository.ContactRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ContactController {
    private ContactRepository repo;

    public ContactController(ContactRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/contacts")
    public List<Contact> getContacts() {
        return repo.findAll();
    }

    @PostMapping("/add")
    public Contact createContact(@RequestBody Contact contact) {
        return repo.save(contact);
    }
}
