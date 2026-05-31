package com.example.demo.rest.dto;


import com.example.demo.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class ProductDtoShort {

    private long id;
    private String name;
    private int coast;

    public static ProductDtoShort toDto(Product product){
        return ProductDtoShort.builder().id(product.getId())
                .coast(Integer.parseInt(product.getCost())).name(product.getName()).build();
    }

    public static Product fromDto(ProductDtoShort productDtoShort, String desc){
        return Product.builder().id(productDtoShort.id).cost(String.valueOf(productDtoShort.coast))
                .name(productDtoShort.name).description(desc).build();
    }


}
