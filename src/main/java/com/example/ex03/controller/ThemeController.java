package com.example.ex03.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {

        // 1. Khởi tạo cookie với tên là "theme_mode" và giá trị được truyền lên
        Cookie themeCookie = new Cookie("theme_mode", theme);

        // 2. Set thời gian sống ít nhất 30 ngày (tính bằng giây: 30 ngày * 24 giờ * 60 phút * 60 giây)
        themeCookie.setMaxAge(30 * 24 * 60 * 60);

        // 3. CỜ CHỐNG XSS (Bắt buộc): Ngăn chặn JavaScript đọc cookie
        themeCookie.setHttpOnly(true);

        // 4. Áp dụng cookie này cho toàn bộ đường dẫn của ứng dụng
        themeCookie.setPath("/");

        // 5. Nạp vào Response để trình duyệt lưu lại
        response.addCookie(themeCookie);
        return "redirect:/";
    }

    @GetMapping("/")
    public String homePage(
            // Tự động lấy cookie, nếu khách mới vào chưa có thì mặc định là "light"
            @CookieValue(value = "theme_mode", defaultValue = "light") String currentTheme,
            Model model) {

        // Đưa giá trị theme vào Model một cách an toàn để Thymeleaf hiển thị
        model.addAttribute("theme", currentTheme);

        return "index";
    }
}