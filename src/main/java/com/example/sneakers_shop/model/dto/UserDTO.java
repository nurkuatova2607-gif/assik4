package com.example.sneakers_shop.model.dto;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String model;
    private String color;
    private String brand;
    private int size;
    private double price;

}