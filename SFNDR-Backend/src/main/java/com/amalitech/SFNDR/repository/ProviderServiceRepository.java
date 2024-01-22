package com.amalitech.SFNDR.repository;

import com.amalitech.SFNDR.entity.Provider;
import com.amalitech.SFNDR.entity.ProviderService;
import com.amalitech.SFNDR.entity.enums.ProjectCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * DAO interface to query {@link com.amalitech.SFNDR.entity.ProviderService} database records
 */
@Repository
public interface ProviderServiceRepository extends JpaRepository<ProviderService, Integer> {
    @Query(value = "SELECT service.provider FROM ProviderService service " +
            "INNER JOIN service.provider provider " +
            "ON service.provider.id = provider.id WHERE " +
            "(service.provider.businessName = :businessName OR :businessName is null) AND " +
            "(service.category = :category OR :category is NULL) AND " +
            "(provider.account.user.fullName = :name OR :name is NULL)")
    List<Provider> findByFilters(@Param("name") String name,
                                 @Param("businessName") String businessName,
                                 @Param("category") ProjectCategories category);

    List<ProviderService> findByApprovedStatus(boolean b);

    Optional<ProviderService> findByUuid(String serviceUuid);
}
