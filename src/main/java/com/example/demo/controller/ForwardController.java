package com.example.demo.controller;

import javax.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 演示Forward传值的Controller
 */
@Controller
public class ForwardController {

    /**
     * 入口方法 - 接收参数并forward到目标页面
     * 访问: http://localhost:8080/forward-test?name=张三&age=25
     */
    @GetMapping("/forward-test")
    public String forwardTest(
            @RequestParam(required = false, defaultValue = "访客") String name,
            @RequestParam(required = false, defaultValue = "18") Integer age,
            HttpServletRequest request) {

        // 方式1: 通过request.setAttribute传递数据
        request.setAttribute("userName", name);
        request.setAttribute("userAge", age);
        request.setAttribute("source", "来自forward-test");

        // 方式2: 传递对象
        UserInfo userInfo = new UserInfo(name, age, "北京");
        request.setAttribute("userInfo", userInfo);

        // 方式3: 传递集合
        java.util.List<String> hobbies = java.util.Arrays.asList("编程", "阅读", "运动");
        request.setAttribute("hobbies", hobbies);

        System.out.println("Forward前 - 准备转发到 /show-data，传递参数: name=" + name + ", age=" + age);

        // forward到另一个请求处理
        return "forward:/show-data";
    }

    /**
     * 目标方法 - 接收forward传递的数据
     */
    @GetMapping("/show-data")
    public String showData(HttpServletRequest request, Model model) {

        // 从request中获取forward传递过来的数据
        String userName = (String) request.getAttribute("userName");
        Integer userAge = (Integer) request.getAttribute("userAge");
        String source = (String) request.getAttribute("source");
        UserInfo userInfo = (UserInfo) request.getAttribute("userInfo");

        System.out.println("Forward后 - 接收到数据: userName=" + userName + ", userAge=" + userAge);

        // 将数据放入Model，传递给HTML页面
        model.addAttribute("userName", userName);
        model.addAttribute("userAge", userAge);
        model.addAttribute("source", source);
        model.addAttribute("userInfo", userInfo);
        model.addAttribute("hobbies", request.getAttribute("hobbies"));
        model.addAttribute("currentTime", new java.util.Date().toString());

        // 返回视图名称（Thymeleaf会自动找到 templates/result.html）
        return "result";
    }

    /**
     * 用户信息类
     */
    public static class UserInfo {
        private String name;
        private Integer age;
        private String city;

        public UserInfo(String name, Integer age, String city) {
            this.name = name;
            this.age = age;
            this.city = city;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Integer getAge() {
            return age;
        }

        public void setAge(Integer age) {
            this.age = age;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }
    }
}
