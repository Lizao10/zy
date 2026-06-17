package com.example.shop.service;

import com.example.shop.model.Order;
import com.example.shop.model.Product;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class OrderService {
    // 模拟一个数据库，存放初始商品数据
    private static final Map<Long, Product> productDB = new HashMap<>();
    static {
        productDB.put(1L, new Product(1L, "特仑苏牛奶", 65.0, 100));
        productDB.put(2L, new Product(2L, "坚果大礼包", 128.0, 10));
    }

    public Product getProductById(Long id) {
        return productDB.get(id);
    }

    /**
     * 核心下单方法（故意留出BUG_001：未对负数和超卖边界做严谨拦截）
     */
    public Order createOrder(Long productId, int quantity) {
        Product product = productDB.get(productId);
        if (product == null) {
            throw new IllegalArgumentException("商品不存在！");
        }
        if (quantity > product.getStock()) {
            throw new RuntimeException("商品库存不足！");
        }

        // 扣减库存
        product.setStock(product.getStock() - quantity);

        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString().substring(0, 8));
        order.setProductId(productId);
        order.setBuyQuantity(quantity);
        order.setTotalPrice(product.getPrice() * quantity);
        order.setStatus("PENDING"); // 初始状态为待出货

        return order;
    }

    /**
     * 核心订单处理方法（完全匹配第4章的白盒测试逻辑！）
     */
    public boolean processOrder(Order order) {
        if (order != null && "PENDING".equals(order.getStatus())) {
            if (order.getTotalPrice() > 0) {
                order.setStatus("SHIPPED"); // 修改状态为已出货
                return true;
            }
        }
        return false;
    }
}