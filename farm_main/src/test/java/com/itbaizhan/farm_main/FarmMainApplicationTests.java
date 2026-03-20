package com.itbaizhan.farm_main;

import com.itbaizhan.farm_common.util.OrderNumberUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
class FarmMainApplicationTests {
    @Autowired
    private OrderNumberUtil orderNumberUtil;

    @Test
    void contextLoads() {
        System.out.println(orderNumberUtil.generateOrderNumber());
        System.out.println(orderNumberUtil.generateOrderNumber());
    }
    @Test
    void generatePassword() {
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "123456";

        // 生成加密密码
        String hashedPassword = encoder.encode(rawPassword);

        System.out.println("========== 密码加密测试 ==========");
        System.out.println("原始密码：" + rawPassword);
        System.out.println("加密后的密码：" + hashedPassword);
        System.out.println("密码验证：" + encoder.matches(rawPassword, hashedPassword));
        System.out.println();
        System.out.println("========== 可用于数据库的 SQL ==========");
        System.out.println("UPDATE sys_user SET password = '" + hashedPassword + "', pwd_update_date = NOW(), update_time = NOW() WHERE user_name = 'admin';");
    }

}
