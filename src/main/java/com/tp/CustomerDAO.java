package com.tp;

//Nome e prontuário da dupla:
//Lucas da Silva Santos CB3030598
//Kaueh Farias Ferreira dos Santos CB3031438

import java.sql.*;
import java.util.*;

public class CustomerDAO {

    public void insert(Customer c) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO customer(cust_name,city,grade,salesman_id) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getCity());
            ps.setInt(3, c.getGrade());
            ps.setInt(4, c.getSalesmanId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Customer> list() {

        List<Customer> lista = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM customer");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Customer c = new Customer();

                c.setId(rs.getInt("customer_id"));
                c.setName(rs.getString("cust_name"));
                c.setCity(rs.getString("city"));
                c.setGrade(rs.getInt("grade"));
                c.setSalesmanId(rs.getInt("salesman_id"));

                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void delete(int id) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "DELETE FROM customer WHERE customer_id=?");

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}