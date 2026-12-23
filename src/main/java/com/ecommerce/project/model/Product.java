package com.ecommerce.project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long productId;

    @NotBlank
    @Size(min = 3, message = "Product name must contain atleast 3 char")
    private String productName;
    @NotBlank
    @Size(min = 6, message = "Product description name must contain atleast 6 char")
    private String description;
    private Integer quantity;
    private Double price;
    private Double specialPrice;
    private Double discount;
    private String image;


    @ManyToOne
    @JoinColumn(name = "category_id")
    @NotBlank
    private Category category;

    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User user;

    @OneToMany(mappedBy = "product" , cascade = {CascadeType.MERGE,CascadeType.PERSIST} , fetch = FetchType.EAGER)
    private List<CartItem> products = new ArrayList<>();
}
