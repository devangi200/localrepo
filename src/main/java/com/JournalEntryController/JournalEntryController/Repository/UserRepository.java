
package com.JournalEntryController.JournalEntryController.Repository;

import com.JournalEntryController.JournalEntryController.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find user by username
    Optional<User> findByUserName(String userName);
}
