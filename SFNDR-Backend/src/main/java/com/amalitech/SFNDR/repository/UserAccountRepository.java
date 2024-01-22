package com.amalitech.SFNDR.repository;

import com.amalitech.SFNDR.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * DAO interface to query {@link com.amalitech.SFNDR.entity.UserAccount} database records
 */
@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Integer> {
    Optional<UserAccount> findByUuid(String uuid);
    List<UserAccount> findByIsProvider(boolean isPro);
}
