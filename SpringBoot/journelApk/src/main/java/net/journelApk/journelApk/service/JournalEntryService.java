package net.journelApk.journelApk.service;

import net.journelApk.journelApk.entity.JournalEntry;
import net.journelApk.journelApk.entity.User;
import net.journelApk.journelApk.repository.JournalEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import net.journelApk.journelApk.service.UserService;
import java.util.List;
import java.util.Optional;


@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository repository;

    @Autowired
    UserService userService;

    public void saveEntry(JournalEntry entry, String userName) {
        User user = userService.findByUsername(userName);

        entry.setUser(user);   // ✅ owning side

        repository.save(entry); // ✅ enough
    }
    public List<JournalEntry> getAll() {
        return repository.findAll();
    }

    public Optional<JournalEntry> getById(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}