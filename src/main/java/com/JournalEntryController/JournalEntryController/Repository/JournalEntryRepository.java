package com.JournalEntryController.JournalEntryController.Repository;

import com.JournalEntryController.JournalEntryController.entity.JournalEntry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JournalEntryRepository
        extends JpaRepository<JournalEntry, Long> {

    // Find all journal entries of a particular user
    List<JournalEntry> findByUserId(Long userId);

    // Find a journal entry by ID and user ID
    Optional<JournalEntry> findByIdAndUserId(Long id, Long userId);
}
