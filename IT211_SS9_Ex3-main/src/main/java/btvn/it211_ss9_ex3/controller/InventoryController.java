package btvn.it211_ss9_ex3.controller;

import btvn.it211_ss9_ex3.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/update")
    public String updateStockAPI(@RequestParam String productId, @RequestParam int qty) {
        inventoryService.updateStock(productId, qty);
        return "Yêu cầu cập nhật kho cho sản phẩm " + productId + " với số lượng " + qty + " đã được xử lý!";
    }
}