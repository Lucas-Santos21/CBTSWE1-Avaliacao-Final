package com.tp;

//Nome e prontuário da dupla:
//Lucas da Silva Santos CB3030598
//Kaueh Farias Ferreira dos Santos CB3031438

import java.sql.*;
import java.util.*;

public class SalesmanDAO {

    public void insert(Salesman s){

        try{

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "INSERT INTO salesman(name,city,commission) VALUES(?,?,?)");

            ps.setString(1,s.getName());
            ps.setString(2,s.getCity());
            ps.setDouble(3,s.getCommission());

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public List<Salesman> list(){

        List<Salesman> lista =
                new ArrayList<>();

        try{

            Connection con =
                    DBConnection.getConnection();

            ResultSet rs =
                    con.createStatement()
                    .executeQuery("SELECT * FROM salesman");

            while(rs.next()){

                Salesman s =
                        new Salesman();

                s.setId(rs.getInt("salesman_id"));
                s.setName(rs.getString("name"));
                s.setCity(rs.getString("city"));
                s.setCommission(rs.getDouble("commission"));

                lista.add(s);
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
                    "DELETE FROM salesman WHERE salesman_id=?");

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}