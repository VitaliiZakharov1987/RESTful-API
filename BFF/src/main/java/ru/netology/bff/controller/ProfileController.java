package ru.netology.bff.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import ru.netology.bff.model.Order;
import ru.netology.bff.model.User;
import ru.netology.bff.profile.UserProfile;

import java.util.List;

@RestController
@RequestMapping("/api/site-bff")
public class ProfileController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/user/{userId}")
    public ResponseEntity<UserProfile> getUserProfile(@PathVariable Long userId) {
        User user = restTemplate.getForObject("http://localhost:8081/api/users/" + userId, User.class);
        List<Order> orders = restTemplate.getForObject("http://localhost:8082/api/orders/by-user/" + userId, List.class);


        UserProfile userProfile = new UserProfile();
        userProfile.setUser(user);
        userProfile.setOrders(orders);

        return ResponseEntity.ok(userProfile);
    }
}
