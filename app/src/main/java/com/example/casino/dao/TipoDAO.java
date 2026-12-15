package com.example.casino.dao;

import com.example.casino.conexion.ConexionSQL;
import com.example.casino.model.Tipo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class TipoDAO {

    public ArrayList<Tipo> listarTipos(){

        ArrayList<Tipo> lista = new ArrayList<>();

        try{

            Connection cn = new ConexionSQL().getConnection();

            String sql = "SELECT * FROM Tipo ORDER BY TipoNombre";

            PreparedStatement ps = cn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Tipo tipo = new Tipo();

                tipo.setTipoId(rs.getInt("TipoId"));
                tipo.setTipoNombre(rs.getString("TipoNombre"));

                lista.add(tipo);

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return lista;

    }

}