package com.example.casino.dao;

import com.example.casino.conexion.ConexionSQL;
import com.example.casino.model.RegistroCasino;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class RegistroCasinoDAO {

    public boolean registrar(RegistroCasino registro){

        try{

            Connection cn = new ConexionSQL().getConnection();

            String sql =
                    "INSERT INTO RegistroCasino(" +
                            "RegistroCasinoFecha," +
                            "RegistroCasinoHora," +
                            "RegistroCasinoDocumento," +
                            "RegistroCasinoNombreUsuario," +
                            "RegistroCasinoEstado," +
                            "TipoId," +
                            "RegistroCasinoLugarEntrega)"+
                            "VALUES(GETDATE(),CONVERT(VARCHAR(8),GETDATE(),108),?,?,?,?,?)";

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setString(1, registro.getDocumento());
            ps.setString(2, registro.getNombre());
            ps.setString(3, registro.getEstado());
            ps.setInt(4, registro.getTipoId());
            ps.setString(5, registro.getLugar());

            return ps.executeUpdate() > 0;

        }catch(Exception e){

            e.printStackTrace();
            return false;

        }

    }

    public boolean yaSolicitoHoy(String documento, int tipoID) throws Exception {

        Connection con = new ConexionSQL().getConnection();

        String sql =
                "SELECT 1 " +
                        "FROM RegistroCasino " +
                        "WHERE RegistroCasinoDocumento = ? " +
                        "AND TipoId = ? " +
                        "AND CAST(RegistroCasinoFecha AS DATE) = CAST(GETDATE() AS DATE)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, documento);
        ps.setInt(2, tipoID);

        ResultSet rs = ps.executeQuery();

        return rs.next();
    }


    public ArrayList<RegistroCasino> historialMes(String documento){

        ArrayList<RegistroCasino> lista = new ArrayList<>();

        try{

            Connection con = new ConexionSQL().getConnection();

            String sql =
                    "SELECT R.RegistroCasinoFecha, " +
                            "R.RegistroCasinoHora, " +
                            "T.TipoNombre " +
                            "FROM RegistroCasino R " +
                            "INNER JOIN Tipo T ON T.TipoId = R.TipoId " +
                            "WHERE R.RegistroCasinoDocumento = ? " +
                            "AND MONTH(R.RegistroCasinoFecha)=MONTH(GETDATE()) " +
                            "AND YEAR(R.RegistroCasinoFecha)=YEAR(GETDATE()) " +
                            "ORDER BY R.RegistroCasinoFecha DESC";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, documento);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                RegistroCasino registro = new RegistroCasino();

                registro.setFecha(rs.getDate("RegistroCasinoFecha"));
                registro.setHora(rs.getString("RegistroCasinoHora"));
                registro.setTipoNombre(rs.getString("TipoNombre"));

                lista.add(registro);

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return lista;

    }

}