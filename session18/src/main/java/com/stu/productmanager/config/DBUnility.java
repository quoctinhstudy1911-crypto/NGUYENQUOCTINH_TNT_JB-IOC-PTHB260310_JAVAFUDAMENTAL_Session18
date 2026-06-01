package com.stu.productmanager.config;

import java.sql.*;

public class DBUnility {
    private static final String URL = "jdbc:postgresql://localhost:5434/product_db";
    private static final String USER = "postgres";
    private static final String PASSWORD ="19052004";
    public static Connection getconnection()
    {
        Connection con = null;
        try
        {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection(URL,USER,PASSWORD);

        }catch (SQLException | ClassNotFoundException e)
        {
            throw new RuntimeException(e);
        }
        return con;
    }
    public static void closeConnection(ResultSet rs,PreparedStatement pstm,CallableStatement call, Connection con)
    {
        if(rs!=null)
        {
            try {
                rs.close();
            }catch (SQLException e)
            {
                throw new RuntimeException(e);
            }
        }
        if(pstm!=null)
        {
            try {
                pstm.close();
            }catch (SQLException e)
            {
                throw new RuntimeException(e);
            }
        }
        if(call!=null)
        {
            try {
                call.close();
            }catch (SQLException e)
            {
                throw new RuntimeException(e);
            }
        }

        if(con!=null)
        {
            try {
                con.close();
            }catch (SQLException e)
            {
                throw new RuntimeException(e);
            }
        }
    }
}
