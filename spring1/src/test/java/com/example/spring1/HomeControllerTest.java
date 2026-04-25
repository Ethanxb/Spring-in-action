package com.example.spring1;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;


//针对HomeController类进行测试
@WebMvcTest(HomeController.class)
public class HomeControllerTest {



    // MockMvc对象，用来模拟SpringMVC对象,测试实现mockMvc
    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testHomePage() throws Exception {
        // 模拟GET请求，并验证返回结果
        mockMvc.perform(get("/"))
                // 验证返回状态码为200
                .andExpect(status().isOk())
                // 验证返回的视图名称为"home"
                .andExpect(view().name("home"))
                // 验证返回的HTML内容中包含"Welcome to..."
                .andExpect(content().string(
                        containsString("Welcome to...")));
    }
}

