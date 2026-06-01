package com.stu.productmanager.presentation;

import com.stu.productmanager.entity.Product;
import com.stu.productmanager.service.ProductService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final ProductService productService = new ProductService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("********************PRODUCT MANAGEMENT********************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên sản phẩm");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Thống kê số lượng sản phẩm theo danh mục");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\nDANH SÁCH TOÀN BỘ SẢN PHẨM:");
                    List<Product> products = productService.getAllProduct();
                    if (products.isEmpty()) {
                        System.out.println("Chưa có sản phẩm nào!");
                    } else {
                        products.forEach(System.out::println);
                    }
                    break;

                case 2:
                    Product product = new Product();
                    System.out.print("Tên sản phẩm: ");
                    product.setProductName(sc.nextLine());
                    System.out.print("Giá sản phẩm: ");
                    product.setProductPrice(Float.parseFloat(sc.nextLine()));
                    System.out.print("Tiêu đề: ");
                    product.setProductTitle(sc.nextLine());
                    System.out.print("Danh mục: ");
                    product.setProductCatalog(sc.nextLine());
                    product.setProductCreate(LocalDate.now());
                    System.out.print("Trạng thái (true/false): ");
                    product.setProductStatus(Boolean.parseBoolean(sc.nextLine()));

                    boolean result = productService.insertProduct(product);
                    System.out.println(result ? "✓ Thêm thành công!" : "✗ Thêm thất bại!");
                    break;

                case 3:
                    System.out.print("Nhập mã sản phẩm cần sửa: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    Product updateProduct = productService.findById(updateId);

                    if (updateProduct == null) {
                        System.out.println("✗ Không tìm thấy sản phẩm!");
                        break;
                    }

                    System.out.println("\nThông tin hiện tại:");
                    System.out.println(updateProduct);

                    System.out.println("\nNhập thông tin mới:");
                    System.out.print("Tên mới: ");
                    updateProduct.setProductName(sc.nextLine());
                    System.out.print("Giá mới: ");
                    updateProduct.setProductPrice(Float.parseFloat(sc.nextLine()));
                    System.out.print("Tiêu đề mới: ");
                    updateProduct.setProductTitle(sc.nextLine());
                    System.out.print("Danh mục mới: ");
                    updateProduct.setProductCatalog(sc.nextLine());
                    System.out.print("Trạng thái mới (true/false): ");
                    updateProduct.setProductStatus(Boolean.parseBoolean(sc.nextLine()));

                    boolean updateResult = productService.updateProduct(updateProduct);
                    System.out.println(updateResult ? "✓ Cập nhật thành công!" : "✗ Cập nhật thất bại!");
                    break;

                case 4:
                    System.out.print("Nhập mã sản phẩm cần xóa: ");
                    int deleteId = Integer.parseInt(sc.nextLine());
                    boolean deleteResult = productService.deleteProduct(deleteId);
                    System.out.println(deleteResult ? "✓ Xóa thành công!" : "✗ Xóa thất bại!");
                    break;

                case 5:
                    System.out.print("Nhập tên sản phẩm cần tìm: ");
                    String keyword = sc.nextLine();
                    List<Product> searchResult = productService.searchProduct(keyword);
                    System.out.println("\nKẾT QUẢ TÌM KIẾM:");
                    if (searchResult.isEmpty()) {
                        System.out.println("Không tìm thấy sản phẩm nào!");
                    } else {
                        searchResult.forEach(System.out::println);
                    }
                    break;

                case 6:
                    List<Product> sortProducts = productService.sortByPriceASC();
                    System.out.println("\nDANH SÁCH SẢN PHẨM THEO GIÁ TĂNG DẦN:");
                    if (sortProducts.isEmpty()) {
                        System.out.println("Chưa có sản phẩm nào!");
                    } else {
                        sortProducts.forEach(System.out::println);
                    }
                    break;

                case 7:
                    List<String> statistics = productService.statisticCatalog();
                    System.out.println("\nTHỐNG KÊ SỐ LƯỢNG SẢN PHẨM THEO DANH MỤC:");
                    if (statistics.isEmpty()) {
                        System.out.println("Chưa có dữ liệu!");
                    } else {
                        statistics.forEach(System.out::println);
                    }
                    break;

                case 8:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 1-8!");
            }
            System.out.println();
        } while (choice != 8);

        sc.close();
    }
}