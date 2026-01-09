package ru.netology.order_info.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "ORDERS")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "userId", nullable = false)
    private Long userId;
    @Column(name = "Сумма заказа", nullable = false)
    private String orderAmount;
    @Column(name = "Валюта заказа")
    private String orderCurrency;
    @ElementCollection
    private List<String> items;
}
