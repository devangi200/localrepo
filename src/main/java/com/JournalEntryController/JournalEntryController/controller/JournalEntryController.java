
package com.JournalEntryController.JournalEntryController.controller;

import com.JournalEntryController.JournalEntryController.entity.JournalEntry;
import com.JournalEntryController.JournalEntryController.entity.User;

import com.JournalEntryController.JournalEntryController.Repository.JournalEntryRepository;
import com.JournalEntryController.JournalEntryController.Repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserRepository userRepository;

    // Get currently logged-in user
    private User getLoggedInUser(Authentication authentication) {

        String userName = authentication.getName();

        return userRepository.findByUserName(userName)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    // GET ALL RECORDS OF LOGGED-IN USER
    @GetMapping("/abc")
    public List<JournalEntry> getAll(Authentication authentication) {

        User user = getLoggedInUser(authentication);

        return journalEntryRepository.findByUserId(user.getId());
    }

    // CREATE JOURNAL ENTRY
    @PostMapping
    public JournalEntry createEntry(
            @RequestBody JournalEntry myEntry,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        myEntry.setId(null);
        myEntry.setUser(user);

        return journalEntryRepository.save(myEntry);
    }

    // GET RECORD BY ID
    @GetMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> getJournalEntryById(
            @PathVariable("myId") Long id,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        return journalEntryRepository
                .findByIdAndUserId(id, user.getId())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE RECORD BY ID
    @DeleteMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> deleteJournalEntryById(
            @PathVariable("myId") Long id,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        return journalEntryRepository
                .findByIdAndUserId(id, user.getId())
                .map(entry -> {
                    journalEntryRepository.delete(entry);
                    return ResponseEntity.ok(entry);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE RECORD BY ID
    @PutMapping("/id/{id}")
    public ResponseEntity<JournalEntry> updateJournalById(
            @PathVariable("id") Long id,
            @RequestBody JournalEntry myEntry,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        return journalEntryRepository
                .findByIdAndUserId(id, user.getId())
                .map(existingEntry -> {

                    existingEntry.setTitle(myEntry.getTitle());
                    existingEntry.setContent(myEntry.getContent());

                    JournalEntry updatedEntry =
                            journalEntryRepository.save(existingEntry);

                    return ResponseEntity.ok(updatedEntry);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
