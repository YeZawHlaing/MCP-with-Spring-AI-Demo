package com.backend.MCP.Server.Demo.mcp;

import com.backend.MCP.Server.Demo.entity.Product;
import com.backend.MCP.Server.Demo.repository.ProductRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class ProductMcpTools {

    private final ProductRepository productRepository;

    public ProductMcpTools(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // ==========================================
    // 1. CREATE PRODUCT
    // ==========================================
    @Tool(description = "Add a new product item to the database inventory")
    @Transactional
    public String addProduct(
            @ToolParam(description = "Product name (e.g., T-shirt)") String name,
            @ToolParam(description = "Unit price amount") BigDecimal price,
            @ToolParam(description = "Currency type, defaults to MMK") String currency,
            @ToolParam(description = "Available stock count") Integer stock,
            @ToolParam(description = "Active user role (ADMIN, SALE_SUPERVISOR, ACCOUNTANT, CASHIER)") String userRole
    ) {
        System.out.println("--> Tool Executed: addProduct [Name: " + name + ", Price: " + price + ", Role: " + userRole + "]");

        if (!hasRole(userRole, "ADMIN", "SALE_SUPERVISOR")) {
            return "Permission Denied: User with role '" + userRole + "' is not allowed to create products.";
        }

        if (name == null || name.isBlank() || price == null || stock == null) {
            return "Failed: Missing required parameters (name, price, stock).";
        }

        Product product = new Product(name, price, currency, stock);
        Product saved = productRepository.save(product);

        return String.format("Successfully added product '%s' (ID: %d) | Price: %s %s | Stock: %d",
                saved.getName(), saved.getId(), saved.getPrice(), saved.getCurrency(), saved.getStock());
    }

    // ==========================================
    // 2. READ / SEARCH PRODUCTS
    // ==========================================
    @Tool(description = "Retrieve all products or search by product name")
    @Transactional(readOnly = true)
    public String getProducts(
            @ToolParam(description = "Optional name filter keyword", required = false) String name
    ) {
        System.out.println("--> Tool Executed: getProducts [Query: " + name + "]");

        List<Product> products;
        if (name != null && !name.isBlank()) {
            products = productRepository.findByNameContainingIgnoreCase(name);
        } else {
            products = productRepository.findAll();
        }

        if (products.isEmpty()) {
            return "No products found in database matching criteria.";
        }

        StringBuilder sb = new StringBuilder("Found " + products.size() + " product(s):\n");
        for (Product p : products) {
            sb.append(String.format("- ID: %d | Name: %s | Price: %s %s | Stock: %d\n",
                    p.getId(), p.getName(), p.getPrice(), p.getCurrency(), p.getStock()));
        }
        return sb.toString();
    }

    // ==========================================
    // 3. UPDATE PRODUCT
    // ==========================================
    @Tool(description = "Update an existing product's stock or price by ID or Name")
    @Transactional
    public String updateProduct(
            @ToolParam(description = "Product ID to update", required = false) Long id,
            @ToolParam(description = "Product Name to update if ID is omitted", required = false) String name,
            @ToolParam(description = "New unit price", required = false) BigDecimal newPrice,
            @ToolParam(description = "New total stock level", required = false) Integer newStock,
            @ToolParam(description = "Active user role (ADMIN, SALE_SUPERVISOR, ACCOUNTANT, CASHIER)") String userRole
    ) {
        System.out.println("--> Tool Executed: updateProduct [ID: " + id + ", Name: " + name + ", Role: " + userRole + "]");

        if (!hasRole(userRole, "ADMIN", "SALE_SUPERVISOR")) {
            return "Permission Denied: User role '" + userRole + "' cannot modify product details.";
        }

        Optional<Product> optionalProduct = Optional.empty();
        if (id != null) {
            optionalProduct = productRepository.findById(id);
        } else if (name != null && !name.isBlank()) {
            optionalProduct = productRepository.findByNameIgnoreCase(name);
        }

        if (optionalProduct.isEmpty()) {
            return "Update failed: Target product not found.";
        }

        Product product = optionalProduct.get();
        if (newPrice != null) product.setPrice(newPrice);
        if (newStock != null) product.setStock(newStock);

        productRepository.save(product);

        return String.format("Product '%s' (ID: %d) updated. New Price: %s %s | New Stock: %d",
                product.getName(), product.getId(), product.getPrice(), product.getCurrency(), product.getStock());
    }

    // ==========================================
    // 4. DELETE PRODUCT
    // ==========================================
    @Tool(description = "Delete a product record from database by ID or Name")
    @Transactional
    public String deleteProduct(
            @ToolParam(description = "Product ID to delete", required = false) Long id,
            @ToolParam(description = "Product Name to delete if ID is omitted", required = false) String name,
            @ToolParam(description = "Active user role (ADMIN, SALE_SUPERVISOR, ACCOUNTANT, CASHIER)") String userRole
    ) {
        System.out.println("--> Tool Executed: deleteProduct [ID: " + id + ", Name: " + name + ", Role: " + userRole + "]");

        if (!hasRole(userRole, "ADMIN")) {
            return "Permission Denied: Only ADMIN can delete products from the database.";
        }

        Optional<Product> optionalProduct = Optional.empty();
        if (id != null) {
            optionalProduct = productRepository.findById(id);
        } else if (name != null && !name.isBlank()) {
            optionalProduct = productRepository.findByNameIgnoreCase(name);
        }

        if (optionalProduct.isEmpty()) {
            return "Delete failed: Product not found.";
        }

        Product product = optionalProduct.get();
        productRepository.delete(product);

        return "Successfully deleted product '" + product.getName() + "' (ID: " + product.getId() + ").";
    }

    // Helper method for role checking
    private boolean hasRole(String userRole, String... allowedRoles) {
        if (userRole == null) return false;
        String normalized = userRole.trim().toUpperCase();
        for (String role : allowedRoles) {
            if (role.equals(normalized)) return true;
        }
        return false;
    }
}