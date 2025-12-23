package com.nathan.contact.controller;

import com.nathan.contact.model.Contact;
import com.nathan.contact.service.ContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @GetMapping
    public String index(
            @RequestParam(value = "name", required = false, defaultValue = "") String name,
            @RequestParam(value = "nameKana", required = false, defaultValue = "") String nameKana,
            @RequestParam(value = "category", required = false, defaultValue = "") String category,
            @RequestParam(value = "page", required = false, defaultValue = "0") int page,
            @RequestParam(value = "size", required = false, defaultValue = "10") int size,
            Model model) {

        Page<Contact> contactsPage = contactService.searchContacts(name, nameKana, category, page, size);

        model.addAttribute("contacts", contactsPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", contactsPage.getTotalPages());
        model.addAttribute("totalItems", contactsPage.getTotalElements());
        model.addAttribute("searchName", name);
        model.addAttribute("searchNameKana", nameKana);
        model.addAttribute("searchCategory", category);

        return "index";
    }

    @GetMapping("/contact/{id}")
    public String viewContact(@PathVariable Long id, Model model) {
        Contact contact = contactService.getContactById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found"));
        model.addAttribute("contact", contact);
        return "contact-detail";
    }

    @GetMapping("/contact/new")
    public String newContactForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "contact-form";
    }

    @GetMapping("/contact/edit/{id}")
    public String editContactForm(@PathVariable Long id, Model model) {
        Contact contact = contactService.getContactById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found"));
        model.addAttribute("contact", contact);
        return "contact-form";
    }

    @PostMapping("/contact/save")
    public String saveContact(@ModelAttribute Contact contact) {
        contactService.saveContact(contact);
        return "redirect:/";
    }

    @PostMapping("/contact/delete/{id}")
    public String deleteContact(@PathVariable Long id) {
        contactService.deleteContact(id);
        return "redirect:/";
    }
}

