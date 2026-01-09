package ru.netology.user_info.model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserData implements CommandLineRunner {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void run(String[] arg) {
        List<User> users = new ArrayList<>();
        users.add(User.builder()
                .fullName("Захаров В.С.")
                .deliveryAddress("Химки")
                .phoneNumber("+77777777777")
                .email("zakharov@yandex.ru")
                .build());
        users.add(User.builder()
                .fullName("Андреева А.А.")
                .deliveryAddress("Тула")
                .phoneNumber("+73333333333")
                .email("andreeva@yandex.ru")
                .build());
        users.add(User.builder()
                .fullName("Козлов П.Н.")
                .deliveryAddress("Мадрид")
                .phoneNumber("+70000000000")
                .email("kozlov@yandex.ru")
                .build());
        users.forEach(user -> entityManager.persist(user));
    }
}
