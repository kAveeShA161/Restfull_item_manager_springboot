package org.httpdemo.market_item_http_handler.services;

import org.httpdemo.market_item_http_handler.dto.ItemDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ItemService {
    private ArrayList<ItemDTO> list;

    public ItemService () {
        this.list = new ArrayList<>();
    }

    public boolean saveItem(ItemDTO itemDTO) {
        for (int i = 0; i < this.list.size(); i++) {
            if (this.list.get(i).getId() == itemDTO.getId()) {
                return false;
            }
        }

        boolean add = list.add(itemDTO);
        System.out.println("Saved success : " + add);
        System.out.println("Item count : " + this.list.size());
        return add;
    }

    public boolean updateItem (ItemDTO itemDTO) {
        for (int i = 0; i < this.list.size(); i++) {
            if (this.list.get(i).getId() == itemDTO.getId()) {
                this.list.get(i).setName(itemDTO.getName());
                this.list.get(i).setQuantity(itemDTO.getQuantity());
                this.list.get(i).setAvailable(itemDTO.getAvailable());
                this.list.get(i).setPrice(itemDTO.getPrice());
                return true;
            }
        }
        return false;
    }

    public boolean deleteItem (int id) {
        for (int i = 0; i < this.list.size(); i++) {
            if (this.list.get(i).getId() == id) {
                this.list.remove(this.list.get(i));
                return true;
            }
        }
        return false;
    }

    public Optional<ItemDTO> searchItem (int id) {
        for (int i = 0; i < this.list.size(); i++) {
            if (this.list.get(i).getId() == id) {
                ItemDTO searchedItem = this.list.get(i);
                return Optional.of(searchedItem);
            }
        }
        return Optional.empty();
    }

    public List<ItemDTO> getAllItems () {
        return this.list;
    }
}
