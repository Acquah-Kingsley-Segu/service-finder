package com.amalitech.SFNDR.repository;

import com.amalitech.SFNDR.entity.Provider;
import com.amalitech.SFNDR.entity.ProviderService;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import com.amalitech.SFNDR.entity.enums.ProviderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
/**
 * JPA repository for the Provider entity.
 * Extends JpaRepository for basic CRUD operations.
 * Includes a custom query to find a Provider by UUID.
 */
public interface ProviderRepository extends JpaRepository<Provider, Integer> {


    /**
     * Retrieves a list of providers with the specified status.
     *
     * @param value The status value to search for.
     * @return A List of providers with the given status.
     */
    List<Provider> findByStatus(ProviderStatus value);

    /**
     * Finds a Provider by its UUID.
     *
     * @param providerUuid The UUID of the provider.
     * @return An Optional containing the Provider, if found.
     */
    Optional <Provider> findByUuid(String providerUuid);
}
