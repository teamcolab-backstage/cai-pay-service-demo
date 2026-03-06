package com.company.cai-pay-service-demo.repository;

import com.company.cai-pay-service-demo.model.Item;
import com.company.cai-pay-service-demo.model.ItemStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** Spring Data JPA repository for {@link Item}. */
@Repository
public interface ItemRepository extends JpaRepository<Item, String> {

    /**
     * Find items by status with pagination.
     *
     * @param status   item status filter
     * @param pageable pagination params
     * @return filtered page
     */
    Page<Item> findByStatus(ItemStatus status, Pageable pageable);
}
