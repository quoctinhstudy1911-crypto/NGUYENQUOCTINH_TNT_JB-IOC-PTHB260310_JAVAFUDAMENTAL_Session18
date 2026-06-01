-- XÂY DỰNG DỮ LIỆU NỀN
CREATE DATABASE product_db;

CREATE TABLE Product(
    Product_Id SERIAL PRIMARY KEY,
    Product_Name VARCHAR(100) NOT NULL UNIQUE,
    Product_Price FLOAT NOT NULL CHECK (   Product_Price > 0 ),
    Product_Title VARCHAR(200) NOT NULL,
    Product_Created DATE NOT NULL,
    Product_Catalog VARCHAR(100),
    Product_Status BIT(1) DEFAULT B'1'
);

INSERT INTO Product
(
    Product_Name,
    Product_Price,
    Product_Title,
    Product_Created,
    Product_Catalog
)
VALUES
    ('Laptop Dell Inspiron',15000000,'Laptop Dell Inspiron i5 16GB RAM','2026-06-01','Laptop'),
    ('iPhone 15',22000000,'Dien thoai iPhone 15 128GB','2026-06-01','Phone'),
    ('Samsung Galaxy S25',21000000,'Dien thoai Samsung Galaxy S25','2026-06-01','Phone'),
    ('Tai nghe Sony WH-1000XM5',8500000,'Tai nghe chong on Sony','2026-06-01','Accessory'),
    ('Ban phim Logitech K380',950000,'Ban phim khong day Logitech','2026-06-01','Accessory');

SELECT * FROM Product;

-- XÂY DỰNG CÁC PROCERDURE
    -- Lấy tất cả thông tin sản phẩm
CREATE OR REPLACE PROCEDURE proc_all_product(
    INOUT result_cusor REFCURSOR
)
language plpgsql
as $$
    begin
        open result_cusor for
        SELECT * FROM Product;
    end;
    $$;

BEGIN;
CALL proc_all_product('cur');
FETCH ALL FROM cur;
COMMIT;

    -- Kiểm tra sự tồn tại của danh mục
    CREATE OR REPLACE PROCEDURE proc_check_catalog(
        p_catalog VARCHAR(100),
        INOUT result_cursor REFCURSOR
    )
        LANGUAGE plpgsql
    AS $$
    BEGIN
        OPEN result_cursor FOR
            SELECT *
            FROM Product
            WHERE Product_Catalog = p_catalog;
    END;
    $$;
    -- Thêm mới một sản phẩm
    CREATE OR REPLACE PROCEDURE proc_insert_product(
        p_name VARCHAR(100),
        p_price FLOAT,
        p_title VARCHAR(200),
        p_created DATE,
        p_catalog VARCHAR(100),
        p_status BIT(1)
    )
        LANGUAGE plpgsql
    AS $$
    BEGIN
        INSERT INTO Product(
            Product_Name,
            Product_Price,
            Product_Title,
            Product_Created,
            Product_Catalog,
            Product_Status
        )
        VALUES(
                  p_name,
                  p_price,
                  p_title,
                  p_created,
                  p_catalog,
                  p_status
              );
    END;
    $$;
    -- Cập nhật một sản phẩm theo mã sản phẩm
    CREATE OR REPLACE PROCEDURE proc_update_product(
        p_id INT,
        p_name VARCHAR(100),
        p_price FLOAT,
        p_title VARCHAR(200),
        p_catalog VARCHAR(100),
        p_status BIT(1)
    )
        LANGUAGE plpgsql
    AS $$
    BEGIN
        UPDATE Product
        SET Product_Name = p_name,
            Product_Price = p_price,
            Product_Title = p_title,
            Product_Catalog = p_catalog,
            Product_Status = p_status
        WHERE Product_Id = p_id;
    END;
    $$;

-- Kiểm tra danh sách procedures
SELECT proname, pronargs
FROM pg_proc
WHERE proname LIKE 'proc_%';
    -- Xóa một sản phẩm theeo mã sản phẩm
    CREATE OR REPLACE PROCEDURE proc_delete_product(
        p_id INT
    )
        LANGUAGE plpgsql
    AS $$
    BEGIN
        DELETE FROM Product
        WHERE Product_Id = p_id;
    END;
    $$;
    -- Lấy thông tin sản phẩm theo mã sản phẩm
    CREATE OR REPLACE PROCEDURE proc_find_product_by_id(
        p_id INT,
        INOUT result_cursor REFCURSOR
    )
        LANGUAGE plpgsql
    AS $$
    BEGIN
        OPEN result_cursor FOR
            SELECT *
            FROM Product
            WHERE Product_Id = p_id;
    END;
    $$;
    -- Tìm kiếm sản phẩm theo tên sản phẩm
    CREATE OR REPLACE PROCEDURE proc_search_product(
        p_name VARCHAR(100),
        INOUT result_cursor REFCURSOR
    )
        LANGUAGE plpgsql
    AS $$
    BEGIN
        OPEN result_cursor FOR
            SELECT *
            FROM Product
            WHERE Product_Name ILIKE '%' || p_name || '%';
    END;
    $$;
    -- Thống kê số lượng sản phẩm theo danh mục
    CREATE OR REPLACE PROCEDURE proc_statistic_catalog(
        INOUT result_cursor REFCURSOR
    )
        LANGUAGE plpgsql
    AS $$
    BEGIN
        OPEN result_cursor FOR
            SELECT Product_Catalog,
                   COUNT(*) AS total_product
            FROM Product
            GROUP BY Product_Catalog;
    END;
    $$;