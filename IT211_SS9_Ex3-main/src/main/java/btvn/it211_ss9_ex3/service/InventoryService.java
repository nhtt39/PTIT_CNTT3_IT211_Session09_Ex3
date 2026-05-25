package btvn.it211_ss9_ex3.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class InventoryService {

    public void updateStock(String productId, int qty) {
        // Áp dụng quy tắc DRY (xóa khai báo thủ công)
        // và tuyệt đối cấm dùng toán tử + bằng cách chuyển sang dùng cặp ngoặc nhọn {}
        log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);

        // ... logic cập nhật kho thực tế
    }
}