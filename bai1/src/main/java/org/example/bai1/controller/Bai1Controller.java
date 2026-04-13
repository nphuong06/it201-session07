package org.example.bai1.controller;

import org.example.bai1.model.RestaurantProfile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

// Giải thích
/*
- Lý do tên của hàng bị null: tên thuộc tính và tên trong thẻ input không khớp
dẫn đến không ánh xạ được trường dữ liệu nên bị null
- Ô checkbox không thể hoạt động vì: checkbox không gửi dữ liệu khi unchecked
*/

@Controller
@RequestMapping("/")
public class Bai1Controller {
    private RestaurantProfile data = new RestaurantProfile();

    @GetMapping
    public String viewRestaurant(Model model) {
        model.addAttribute("restaurant", new RestaurantProfile());
        return "restaurant";
    }

    @PostMapping("/save")
    public String saveRestaurant(@ModelAttribute("restaurant") RestaurantProfile restaurantProfile) {
        data.setName(restaurantProfile.getName());
        data.setPhone(restaurantProfile.getPhone());
        data.setActive(restaurantProfile.isActive());
        return "redirect:/restaurant-detail";
    }

    @GetMapping("/restaurant-detail")
    public String viewRestaurantDetail(Model model) {
        model.addAttribute("data", data);
        return "restaurant-detail";
    }
}
