package com.stu.productmanager.dao;

import com.stu.productmanager.config.DBUnility;
import com.stu.productmanager.entity.Product;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {

    public List<Product> getAllProduct() {
        List<Product> products = new ArrayList<>();
        Connection conn = null;
        CallableStatement call = null;
        ResultSet rs = null;
        try {
            conn = DBUnility.getconnection();
            call = conn.prepareCall("CALL proc_all_product(?)");
            call.registerOutParameter(1, Types.REF_CURSOR);
            call.execute();
            rs = (ResultSet) call.getObject(1);
            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setProductName(rs.getString("product_name"));
                p.setProductPrice(rs.getFloat("product_price"));
                p.setProductTitle(rs.getString("product_title"));
                p.setProductCreate(rs.getDate("product_created").toLocalDate());
                p.setProductCatalog(rs.getString("product_catalog"));
                p.setProductStatus(rs.getBoolean("product_status"));
                products.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUnility.closeConnection(rs, null, call, conn);
        }
        return products;
    }

    public boolean insertProduct(Product product) {
        Connection conn = null;
        CallableStatement call = null;
        try {
            conn = DBUnility.getconnection();
            call = conn.prepareCall("CALL proc_insert_product(?,?,?,?,?,?)");
            call.setString(1, product.getProductName());
            call.setFloat(2, product.getProductPrice());
            call.setString(3, product.getProductTitle());
            call.setDate(4, Date.valueOf(product.getProductCreate()));
            call.setString(5, product.getProductCatalog());
            call.setObject(6, product.getProductStatus() ? 1 : 0, Types.BIT);
            call.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUnility.closeConnection(null, null, call, conn);
        }
    }

    public Product findById(int productId) {
        Product product = null;
        Connection conn = null;
        CallableStatement call = null;
        ResultSet rs = null;
        try {
            conn = DBUnility.getconnection();
            call = conn.prepareCall("CALL proc_find_product_by_id(?,?)");
            call.setInt(1, productId);
            call.registerOutParameter(2, Types.REF_CURSOR);
            call.execute();
            rs = (ResultSet) call.getObject(2);
            if (rs.next()) {
                product = new Product();
                product.setProductId(rs.getInt("product_id"));
                product.setProductName(rs.getString("product_name"));
                product.setProductPrice(rs.getFloat("product_price"));
                product.setProductTitle(rs.getString("product_title"));
                product.setProductCatalog(rs.getString("product_catalog"));
                product.setProductStatus(rs.getBoolean("product_status"));
                product.setProductCreate(rs.getDate("product_created").toLocalDate());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUnility.closeConnection(rs, null, call, conn);
        }
        return product;
    }

    public boolean updateProduct(Product product) {
        Connection conn = null;
        CallableStatement call = null;
        try {
            conn = DBUnility.getconnection();
            call = conn.prepareCall("CALL proc_update_product(?,?,?,?,?,?)");
            call.setInt(1, product.getProductId());
            call.setString(2, product.getProductName());
            call.setFloat(3, product.getProductPrice());
            call.setString(4, product.getProductTitle());
            call.setString(5, product.getProductCatalog());
            call.setObject(6, product.getProductStatus() ? 1 : 0, Types.BIT);
            call.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUnility.closeConnection(null, null, call, conn);
        }
    }

    public boolean deleteProduct(int productId) {
        Connection conn = null;
        CallableStatement call = null;
        try {
            conn = DBUnility.getconnection();
            call = conn.prepareCall("CALL proc_delete_product(?)");
            call.setInt(1, productId);
            call.execute();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            DBUnility.closeConnection(null, null, call, conn);
        }
    }

    public List<Product> searchProduct(String keyword) {
        List<Product> products = new ArrayList<>();
        Connection conn = null;
        CallableStatement call = null;
        ResultSet rs = null;
        try {
            conn = DBUnility.getconnection();
            call = conn.prepareCall("CALL proc_search_product(?,?)");
            call.setString(1, keyword);
            call.registerOutParameter(2, Types.REF_CURSOR);
            call.execute();
            rs = (ResultSet) call.getObject(2);
            while (rs.next()) {
                Product p = new Product();
                p.setProductId(rs.getInt("product_id"));
                p.setProductName(rs.getString("product_name"));
                p.setProductPrice(rs.getFloat("product_price"));
                p.setProductTitle(rs.getString("product_title"));
                p.setProductCatalog(rs.getString("product_catalog"));
                p.setProductStatus(rs.getBoolean("product_status"));
                products.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUnility.closeConnection(rs, null, call, conn);
        }
        return products;
    }

    public List<String> statisticCatalog() {
        List<String> result = new ArrayList<>();
        Connection conn = null;
        CallableStatement call = null;
        ResultSet rs = null;
        try {
            conn = DBUnility.getconnection();
            call = conn.prepareCall("CALL proc_statistic_catalog(?)");
            call.registerOutParameter(1, Types.REF_CURSOR);
            call.execute();
            rs = (ResultSet) call.getObject(1);
            while (rs.next()) {
                result.add("Danh mục: " + rs.getString("product_catalog") + " | Số lượng: " + rs.getInt("total_product"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUnility.closeConnection(rs, null, call, conn);
        }
        return result;
    }
}