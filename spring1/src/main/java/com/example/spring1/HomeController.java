package com.example.spring1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
// @Controller注解, 表示这个类是一个控制器, 可以处理HTTP请求,
// 并返回一个视图名称，被spring识别到
@Controller
public class HomeController {
    // @GetMapping("/")注解, 表示这个方法处理GET请求,浏览器可以直接访问到
    @GetMapping("/")
    // 返回一个视图home名称, 被spring识别到,路径是src/main/resources/templates/
    public String home() {
        return "home";
    }
    //只写上面的，不写路径下的src/main/resources/templates/的home.html，
    // 则会出现404错误

}