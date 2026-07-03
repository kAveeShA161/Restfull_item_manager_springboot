package org.httpdemo.market_item_http_handler.api;

import org.httpdemo.market_item_http_handler.dto.ItemDTO;
import org.httpdemo.market_item_http_handler.services.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.HttpURLConnection;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping (value = "/item")
public class ItemController {
    private ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping (consumes = "application/json")
    public ResponseEntity save(@RequestBody ItemDTO itemDTO) {
        boolean isSaved = this.itemService.saveItem(itemDTO);
        if (isSaved) {
            return ResponseEntity.ok("Item Saved Successfully");
        }

        return ResponseEntity.badRequest().build();
    }

    @PutMapping(consumes = "application/json")
    public ResponseEntity update(@RequestBody ItemDTO itemDTO) {
        boolean isUpdated = this.itemService.updateItem(itemDTO);
        if (isUpdated) {
            return ResponseEntity.ok("Updated Successfully.");
        }

        return ResponseEntity.badRequest().build();
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity delete(@PathVariable int id) {
        boolean isDeleted = this.itemService.deleteItem(id);
        if (isDeleted) {
            return ResponseEntity.status(HttpURLConnection.HTTP_NO_CONTENT).build();
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity search(@PathVariable int id) {
        Optional<ItemDTO> searchedItem = this.itemService.searchItem(id);
        if (searchedItem.isPresent()) {
            return ResponseEntity.ok(searchedItem.get());
        }
        return ResponseEntity.badRequest().body("Item not found");
    }

    @GetMapping
    public ResponseEntity getAll() {
        List<ItemDTO> allItems = this.itemService.getAllItems();
        if (allItems.size() == 0) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(allItems);
    }
}
