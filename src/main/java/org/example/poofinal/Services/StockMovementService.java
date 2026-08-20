package org.example.poofinal.Services;

import org.example.poofinal.Dao.ProductDao;
import org.example.poofinal.Dao.StockMovementDao;
import org.example.poofinal.Models.MovementType;
import org.example.poofinal.Models.Product;
import org.example.poofinal.Models.StockModel;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class StockMovementService {

    private final StockMovementDao stockMovementDao;
    private final ProductDao productDao;

    public StockMovementService(
            StockMovementDao stockMovementDao,
            ProductDao productDao
    ) {
        this.stockMovementDao = stockMovementDao;
        this.productDao = productDao;
    }

    public StockModel create(StockModel movement) throws Exception {

        if (movement.getProductId() == null ||
                movement.getProductId().isBlank()) {

            throw new IllegalArgumentException(
                    "Le produit est obligatoire"
            );
        }

        if (movement.getMovementType() == null) {

            throw new IllegalArgumentException(
                    "Le type de mouvement est obligatoire"
            );
        }

        if (movement.getQuantity() <= 0) {

            throw new IllegalArgumentException(
                    "La quantité doit être supérieure à 0"
            );
        }

        Product product = productDao.findById(
                movement.getProductId()
        );

        if (product == null) {
            throw new IllegalArgumentException(
                    "Produit introuvable"
            );
        }

        int currentStock =
                stockMovementDao.getStock(
                        movement.getProductId()
                );

        if (movement.getMovementType() == MovementType.OUT
                && movement.getQuantity() > currentStock) {

            throw new IllegalArgumentException(
                    "Stock insuffisant"
            );
        }

        movement.setId(UUID.randomUUID().toString());
        movement.setCreatedAt(Instant.now());

        stockMovementDao.save(movement);

        return movement;
    }

    public List<StockModel> findAll() throws Exception {
        return stockMovementDao.findAll();
    }

    public List<StockModel> findByType(
            MovementType type
    ) throws Exception {
        return stockMovementDao.findByType(type);
    }

    public List<StockModel> findByProductId(
            String productId
    ) throws Exception {

        Product product = productDao.findById(productId);

        if (product == null) {
            throw new IllegalArgumentException(
                    "Produit introuvable"
            );
        }

        return stockMovementDao.findByProductId(productId);
    }

    public int getStock(String productId) throws Exception {

        Product product = productDao.findById(productId);

        if (product == null) {
            throw new IllegalArgumentException(
                    "Produit introuvable"
            );
        }

        return stockMovementDao.getStock(productId);
    }
}
