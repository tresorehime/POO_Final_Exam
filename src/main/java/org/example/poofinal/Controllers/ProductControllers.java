package org.example.poofinal.Controllers;

import org.example.poofinal.Models.Product;
import org.example.poofinal.Services.ProductServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductControllers {

    private final ProductServices productService;
    private final StockMovementService stockMovementService;

    public ProductControllers(ProductServices productService, StockMovementService stockMovementService) {
        this.productService = productService;
        this.stockMovementService = stockMovementService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable String id) {
        return productService.getProductById(id);
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @GetMapping("/{id}/stock-movements")
    public List<StockMovement> getProductStockMovements(@PathVariable String id) {
        return stockMovementService.getMovementsByProduct(id);
    }


    @GetMapping("/{id}/stock")
    public Map<String, Object> getProductStock(@PathVariable String id) {
        int stock = productService.getCurrentStock(id);
        return Map.of("productId", id, "stock", stock);
    }

}
