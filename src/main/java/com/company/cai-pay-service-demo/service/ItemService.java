package com.company.cai-pay-service-demo.service;

import com.company.cai-pay-service-demo.dto.CreateItemRequest;
import com.company.cai-pay-service-demo.dto.UpdateItemRequest;
import com.company.cai-pay-service-demo.model.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/** Service contract for Item domain operations. */
public interface ItemService {

    /**
     * Returns a paginated list of all items.
     *
     * @param pageable pagination and sort params
     * @return page of items
     */
    Page<Item> getItems(Pageable pageable);

    /**
     * Finds an item by its unique ID.
     *
     * @param id the item UUID
     * @return the found item
     * @throws com.company.cai-pay-service-demo.exception.ItemNotFoundException if not found
     */
    Item getItemById(String id);

    /**
     * Creates a new item from the given request.
     *
     * @param request creation payload
     * @return persisted item
     */
    Item createItem(CreateItemRequest request);

    /**
     * Updates an existing item.
     *
     * @param id      the item UUID
     * @param request update payload
     * @return updated item
     */
    Item updateItem(String id, UpdateItemRequest request);

    /**
     * Deletes an item by ID.
     *
     * @param id the item UUID
     */
    void deleteItem(String id);
}
