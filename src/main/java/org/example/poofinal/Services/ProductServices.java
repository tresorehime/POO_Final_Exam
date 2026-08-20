package org.example.poofinal.Services;

import org.example.poofinal.Dao.ProductDao;
import org.example.poofinal.Dao.StockMovementDao;
import org.example.poofinal.Models.Product;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service

public class ProductServices {
    private final StockMovementDao stockMovementDao;
    private final ProductDao productDao;

    public ProductServices(StockMovementDao stockMovementDao, ProductDao productDao) {
        this.stockMovementDao = stockMovementDao;
        this.productDao = productDao;
    }

    public List<Product> getAllProducts() {
        return productDao.findAll();
    }

    public Product getProductById(String id) {
        Product product = productDao.findById(id);
        if (product == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "produit non trouvé : " + id);
        }
        return product;
    }

    public Product createProduct(Product product) {
        return productDao.createProduct(product);
    }

    public int getCurrentStock(String productId) throws Exception {
        getProductById(productId);
        return stockMovementDao.getStock(productId);
    }
}
