package org.example.poofinal.Models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

 @AllArgsConstructor
 @Getter
 @Setter

public class Product {
    private String id;
    private String name;
    private String description;
    private BigDecimal unitPrice;

}
