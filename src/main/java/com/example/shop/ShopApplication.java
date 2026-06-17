package com.example.shop;

import lombok.Data;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Service;
import java.util.*;

@SpringBootApplication
@RestController
public class ShopApplication {
    public static void main(String[] args) { SpringApplication.run(ShopApplication.class, args); }

    // --- 模块1：订单结算 ---
    @PostMapping("/api/order")
    public Order placeOrder(@RequestParam Long productId, @RequestParam int quantity) {
        return orderService.createOrder(productId, quantity);
    }

    // --- 模块2：库存管理 ---
    @PostMapping("/api/admin/stock")
    public String updateStock(@RequestParam Long productId, @RequestParam int newStock) {
        orderService.updateStock(productId, newStock);
        return "库存更新为: " + newStock;
    }

    // --- Service 逻辑层 ---
    @Service
    public static class OrderService {
        private final Map<Long, Product> db = new HashMap<>();
        { db.put(1L, new Product(1L, "测试商品", 100.0, 50)); }

        public Order createOrder(Long pId, int qty) {
            Product p = db.get(pId);
            if (qty <= 0 || qty > p.getStock()) {
                throw new RuntimeException("数量非法或库存不足");
            }
            p.setStock(p.getStock() - qty);
            Order o = new Order();
            o.setOrderId(UUID.randomUUID().toString().substring(0, 8));
            o.setTotalPrice(p.getPrice() * qty);
            o.setStatus("PENDING");
            return o;
        }
        public void updateStock(Long pId, int stock) { db.get(pId).setStock(stock); }
    }

    @org.springframework.beans.factory.annotation.Autowired
    private OrderService orderService;
}

@Data
class Product {
    private Long id; private String name; private double price; private int stock;
    public Product(Long i, String n, double p, int s) { this.id=i; this.name=n; this.price=p; this.stock=s; }
}
@Data
class Order { private String orderId; private double totalPrice; private String status; }