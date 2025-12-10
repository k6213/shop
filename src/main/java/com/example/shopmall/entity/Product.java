package com.example.shopmall.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Arrays;
import java.util.List;

@Entity
@Getter
@Setter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private int price;
    private String imageUrl;
    private int stock;
    private String category;
    
    // 기본 카테고리 목록
    public static final List<String> DEFAULT_CATEGORIES = Arrays.asList(
        "전자기기",
        "식품",
        "학용품",
        "생활용품",
        "패션"
    );
}
