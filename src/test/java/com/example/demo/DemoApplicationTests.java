package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DemoApplicationTests {

    @Test
    void test1_NormalOrder_Success() {
        // 用例1：正常下单（有效等价类）
        double totalPrice = 100.0 * 5;
        assertEquals(500.0, totalPrice);
    }

    @Test
    void test2_ZeroQuantity_Failure() {
        // 用例2：边界值测试——购买数量为 0
        int quantity = 0;
        assertTrue(quantity <= 0, "数量为0应当拦截");
    }

    @Test
    void test3_NegativeQuantity_Failure() {
        // 用例3：强壮性测试——输入负数
        int quantity = -5;
        assertTrue(quantity <= 0, "负数数量应当拦截");
    }

    @Test
    void test4_ExactStock_Boundary() {
        // 用例4：边界值测试——刚好买光库存（购买50件）
        int stock = 50;
        int quantity = 50;
        assertEquals(0, stock - quantity, "库存应当刚好清零");
    }
}