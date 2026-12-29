package com.manmeet.ProductCatalogService.controller.util;

import com.manmeet.ProductCatalogService.dto.CategoryDto;
import com.manmeet.ProductCatalogService.dto.ProductDto;
import com.manmeet.ProductCatalogService.model.Category;
import com.manmeet.ProductCatalogService.model.Product;

public final class ProductTestDataUtil {

    private ProductTestDataUtil() {
    }

    public static Product product(Long id, String name, String description, Double price, String imageUrl) {
        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setDescription(description);
        product.setPrice(price);
        product.setImageUrl(imageUrl);
        return product;
    }

    public static Category category(Long id, String name, String description) {
        Category category = new Category();
        category.setId(id);
        category.setName(name);
        category.setDescription(description);
        return category;
    }

    public static ProductDto productDto(Long id, String name, String description, Double price, String imageUrl) {
        ProductDto productDto = new ProductDto();
        productDto.setId(id);
        productDto.setName(name);
        productDto.setDescription(description);
        productDto.setPrice(price);
        productDto.setImageUrl(imageUrl);
        return productDto;
    }

    public static CategoryDto categoryDto(Long id, String name, String description) {
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(id);
        categoryDto.setName(name);
        categoryDto.setDescription(description);
        return categoryDto;
    }

    public static Product laptop() {
        Product laptop = product(2L, "Laptop", "Portable computer", 899.99, "/laptop.png");
        laptop.setCategory(electronics());
        return laptop;
    }

    public static ProductDto laptopDto() {
        ProductDto laptop = productDto(2L, "Laptop", "Portable computer", 899.99, "/laptop.png");
        laptop.setCategory(electronicsDto());
        return laptop;
    }

    public static Product desk() {
        return product(3L, "Desk", "Office desk", 150.0, "/desk.png");
    }

    public static ProductDto deskDto() {
        return productDto(3L, "Desk", "Office desk", 150.0, "/desk.png");
    }

    public static Product updatedLaptop() {
        Product laptop = product(2L, "Updated laptop", "Updated description", 999.0, "/updated.png");
        laptop.setCategory(electronics());
        return laptop;
    }

    public static ProductDto updatedLaptopDto() {
        ProductDto laptop = productDto(2L, "Updated laptop", "Updated description", 999.0, "/updated.png");
        laptop.setCategory(electronicsDto());
        return laptop;
    }

    public static ProductDto newDeskDto() {
        return productDto(0L, "Desk", "Office desk", 150.0, "/desk.png");
    }

    public static Product addedDesk() {
        return product(4L, "Desk", "Office desk", 150.0, "/desk.png");
    }

    public static ProductDto addedDeskDto() {
        return productDto(4L, "Desk", "Office desk", 150.0, "/desk.png");
    }

    private static Category electronics() {
        return category(7L, "Electronics", "Electronic devices");
    }

    private static CategoryDto electronicsDto() {
        return categoryDto(7L, "Electronics", "Electronic devices");
    }
}
