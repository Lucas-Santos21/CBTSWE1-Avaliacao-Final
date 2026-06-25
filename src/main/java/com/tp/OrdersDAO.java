package com.tp;

//Nome e prontuário da dupla:
//Lucas da Silva Santos CB3030598
//Kaueh Farias Ferreira dos Santos CB3031438

import java.sql.*;
import java.util.*;

public class OrdersDAO {

    public void insert(Orders o){

        try{

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "INSERT INTO orders(purch_amt,ord_date,customer_id,salesman_id) VALUES(?,?,?,?)");

            ps.setDouble(1,o.getPurchAmt());

            ps.setDate(
                    2,
                    new java.sql.Date(
                    o.getDate().getTime()));

            ps.setInt(3,o.getCustomerId());
            ps.setInt(4,o.getSalesmanId());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public List<Orders> list(){

        List<Orders> lista =
                new ArrayList<>();

        try{

            Connection con =
                    DBConnection.getConnection();

            ResultSet rs =
                    con.createStatement()
                    .executeQuery("SELECT * FROM orders");

            while(rs.next()){

                Orders o =
                        new Orders();

                o.setId(rs.getInt("ord_no"));
                o.setPurchAmt(rs.getDouble("purch_amt"));
                o.setDate(rs.getDate("ord_date"));
                o.setCustomerId(rs.getInt("customer_id"));
                o.setSalesmanId(rs.getInt("salesman_id"));

                lista.add(o);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return lista;
    }
    
    public void delete(int id){

        try{

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "DELETE FROM orders WHERE ord_no=?");

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}