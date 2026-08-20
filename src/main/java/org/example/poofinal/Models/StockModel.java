package org.example.poofinal.Models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockModel {

    private String id;
    private String productId;
    private Instant createdAt;
    private MovementType movementType;
    private int quantity;

}