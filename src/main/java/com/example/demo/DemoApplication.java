package com.example.demo; // 确保和你项目创建时的包名一模一样

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Service;
import java.util.*;

@SpringBootApplication
@RestController // 这一行极其重要，加了这个，Spring 才能识别接口
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // --- 访问这个地址就不会报404了 ---
    @GetMapping("/")
    public String home() {
        return "系统运行正常！请访问：http://localhost:8080/api/order?productId=1&quantity=1";
    }

    // --- 下单接口 ---
    @GetMapping("/api/order")
    public String placeOrder(@RequestParam Long productId, @RequestParam int quantity) {
        return "下单成功！商品ID: " + productId + ", 数量: " + quantity;
    }
}