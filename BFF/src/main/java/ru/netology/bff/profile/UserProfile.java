package ru.netology.bff.profile;


import lombok.Getter;
import lombok.Setter;
import ru.netology.bff.model.Order;
import ru.netology.bff.model.User;

import java.util.List;

@Getter
@Setter
public class UserProfile {
    private User user;
    private List<Order> orders;

}
