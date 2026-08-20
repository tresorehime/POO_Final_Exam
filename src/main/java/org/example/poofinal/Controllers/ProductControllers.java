package org.example.poofinal.Controllers;

import org.example.poofinal.Models.Product;
import org.example.poofinal.Models.StockModel;
import org.example.poofinal.Services.ProductServices;
import org.example.poofinal.Services.StockMovementService;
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
    public List<StockModel> getProductStockMovements(@PathVariable String id) throws Exception {
        return stockMovementService.findByProductId(id);
    }


    @GetMapping("/{id}/stock")
    public Map<String, Object> getProductStock(@PathVariable String id) throws Exception {
        int stock = productService.getCurrentStock(id);
        return Map.of("productId", id, "stock", stock);
    }

}
