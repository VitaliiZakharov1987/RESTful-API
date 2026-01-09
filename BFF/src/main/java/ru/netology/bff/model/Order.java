package ru.netology.bff.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class Order {
    private Long id;
    private Long userId;
    private BigDecimal totalAmount;
    private String currency;
    private List<String> items;
}
