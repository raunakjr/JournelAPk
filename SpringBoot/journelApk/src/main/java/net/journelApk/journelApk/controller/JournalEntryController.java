package net.journelApk.journelApk.controller;

import net.journelApk.journelApk.entity.JournalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private Map<Long, JournalEntry> journelEntries=new HashMap<Long, JournalEntry>();

    @GetMapping()
    public List<JournalEntry> getAll() {
        return new ArrayList<JournalEntry>(journelEntries.values());
    }

    @PostMapping
    public void createEntry(@RequestBody JournalEntry inputJournalEntry) {
        journelEntries.put(inputJournalEntry.getId(), inputJournalEntry);

    }

    @GetMapping("id/{myid}")
    public JournalEntry getEntry(@PathVariable Long myid) {
        return journelEntries.get(myid);
    }

    @DeleteMapping("id/{myid}")
    public JournalEntry deleteEntry(@PathVariable Long myid) {
        return journelEntries.remove(myid);
    }

    @PutMapping("id/{myid}")
    public JournalEntry updateEntry(@PathVariable Long myid, @RequestBody JournalEntry inputJournalEntry) {
        return journelEntries.put(myid, inputJournalEntry);
    }
}
