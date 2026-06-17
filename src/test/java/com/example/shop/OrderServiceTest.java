package com.example.shop;

import com.example.shop.model.Order;
import com.example.shop.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.testng.annotations.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Test
    public void testProcessOrder_Success() {
        // 用例1：传入状态为PENDING且总价大于0的订单 -> 预期应该成功转为SHIPPED并返回true
        Order order = new Order();
        order.setStatus("PENDING");
        order.setTotalPrice(150.0);

        boolean result = orderService.processOrder(order);

        assertTrue(result);
        assertEquals("SHIPPED", order.getStatus());
    }

    @Test
    public void testProcessOrder_WrongStatus() {
        // 用例2：传入非PENDING状态的订单 -> 预期判定1为假，返回false
        Order order = new Order();
        order.setStatus("COMPLETED");

        boolean result = orderService.processOrder(order);

        assertFalse(result);
    }

    // 在类里添加这个方法
    @GetMapping("/")
    public String index() {
        return "欢迎来到商品交易系统，访问 /api/order?productId=1&quantity=1 进行下单测试！";
    }
}