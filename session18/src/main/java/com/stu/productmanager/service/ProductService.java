package com.stu.productmanager.service;

import com.stu.productmanager.dao.ProductDao;
import com.stu.productmanager.entity.Product;

import java.util.Comparator;
import java.util.List;

public class ProductService {
    private final ProductDao PRODUCT_DAO = new ProductDao();

    public List<Product> getAllProduct() {
        return PRODUCT_DAO.getAllProduct();
    }

    public boolean insertProduct(Product product) {
        if (product.getProductName() == null || product.getProductName().isBlank()) {
            System.err.println("Tên sản phẩm không được để trống");
            return false;
        }

        if (product.getProductPrice() <= 0) {
            System.err.println("Giá sản phẩm phải lớn hơn 0");
            return false;
        }

        if (product.getProductTitle() == null || product.getProductTitle().isBlank()) {
            System.err.println("Tiêu đề không được để trống");
            return false;
        }

        if (product.getProductStatus() == null) {
            System.err.println("Trạng thái không được để trống");
            return false;
        }

        return PRODUCT_DAO.insertProduct(product);
    }

    public Product findById(int productId) {
        if (productId <= 0) {
            System.err.println("Mã sản phẩm không hợp lệ");
            return null;
        }
        return PRODUCT_DAO.findById(productId);
    }

    public boolean updateProduct(Product product) {
        if (product.getProductId() <= 0) {
            System.err.println("Mã sản phẩm không hợp lệ");
            return false;
        }

        if (product.getProductName() == null || product.getProductName().isBlank()) {
            System.err.println("Tên sản phẩm không được để trống");
            return false;
        }

        if (product.getProductPrice() <= 0) {
            System.err.println("Giá sản phẩm phải lớn hơn 0");
            return false;
        }

        if (product.getProductTitle() == null || product.getProductTitle().isBlank()) {
            System.err.println("Tiêu đề không được để trống");
            return false;
        }

        if (product.getProductStatus() == null) {
            System.err.println("Trạng thái không được để trống");
            return false;
        }

        return PRODUCT_DAO.updateProduct(product);
    }

    public boolean deleteProduct(int productId) {
        if (productId <= 0) {
            System.err.println("Mã sản phẩm không hợp lệ");
            return false;
        }
        return PRODUCT_DAO.deleteProduct(productId);
    }

    public List<Product> searchProduct(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            System.err.println("Từ khóa tìm kiếm không được để trống");
            return List.of();
        }
        return PRODUCT_DAO.searchProduct(keyword);
    }

    public List<Product> sortByPriceASC() {
        List<Product> products = PRODUCT_DAO.getAllProduct();
        products.sort(Comparator.comparing(Product::getProductPrice));
        return products;
    }

    public List<String> statisticCatalog() {
        return PRODUCT_DAO.statisticCatalog();
    }
}