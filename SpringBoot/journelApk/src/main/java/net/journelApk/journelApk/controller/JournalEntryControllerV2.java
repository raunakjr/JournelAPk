package net.journelApk.journelApk.controller;

import net.journelApk.journelApk.entity.JournalEntry;
import net.journelApk.journelApk.entity.User;
import net.journelApk.journelApk.service.JournalEntryService;
import net.journelApk.journelApk.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/_journal")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService service;

    @Autowired
    private UserService userService;

    // CREATE
    @PostMapping("{userName}")
    public void createEntry(@RequestBody JournalEntry entry, @PathVariable String userName) {

        service.saveEntry(entry,userName);

    }

    // GET ALL
    @GetMapping("{userName}")
    public List<JournalEntry> getAllJournelEntriesForUser(@PathVariable String userName) {
        User user=userService.findByUsername(userName);
        return user.getJournalEntries();
    }

    // GET BY ID
    @GetMapping("/id/{id}")
    public JournalEntry getEntry(@PathVariable Long id) {
        return service.getById(id).orElse(null);
    }

    // DELETE
    @DeleteMapping("/id/{id}")
    public String deleteEntry(@PathVariable Long id) {
        service.deleteById(id);
        return "Deleted";
    }

    // UPDATE
    @PutMapping("/id/{userName}/{id}")
    public JournalEntry updateEntry(@PathVariable Long id,
                                    @RequestBody JournalEntry entry, @PathVariable String userName) {

        JournalEntry existing = service.getById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(entry.getTitle());
            existing.setContent(entry.getContent());
            service.saveEntry(existing,userName);
        }
//        return null;
        return null;
    }
}