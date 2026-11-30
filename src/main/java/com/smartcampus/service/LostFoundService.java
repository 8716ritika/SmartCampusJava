package com.smartcampus.service;

import com.smartcampus.model.LostFoundItem;
import com.smartcampus.storage.FileStorage;

import java.util.List;
import java.util.UUID;

public class LostFoundService {

    private static final String FILE_NAME = "lost-found.dat";

    private List<LostFoundItem> items =
            FileStorage.loadList(FILE_NAME);

    public void reportItem(String studentId,
                           String itemName,
                           String description,
                           String location,
                           String type) {

        LostFoundItem item = new LostFoundItem(
                UUID.randomUUID().toString(),
                studentId,
                itemName,
                description,
                location,
                type
        );

        items.add(item);
        FileStorage.saveList(items, FILE_NAME);
    }

    public List<LostFoundItem> getAllItems() {
        return items;
    }

    public boolean updateItemStatus(String itemId,
                                    String newStatus) {

        for (LostFoundItem item : items) {
            if (item.getItemId().equals(itemId)) {
                item.setStatus(newStatus);
                FileStorage.saveList(items, FILE_NAME);
                return true;
            }
        }

        return false;
    }
}