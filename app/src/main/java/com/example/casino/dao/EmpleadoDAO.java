package com.example.casino.dao;

import com.example.casino.conexion.ConexionSQL;
import com.example.casino.model.Empleado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmpleadoDAO {

    public Empleado login(String documento,String password){

        Empleado empleado = null;

        try{

            Connection cn = new ConexionSQL().getConnection();

            String sql="SELECT * FROM Empleados " +
                    "WHERE EmpleadosDocumento=? " +
                    "AND EmpleadosContraseña=? " +
                    "AND EmpleadosActivo=1";

            PreparedStatement ps=cn.prepareStatement(sql);

            ps.setString(1,documento);
            ps.setString(2,password);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                empleado = new Empleado();

                empleado.setDocumento(
                        rs.getString("EmpleadosDocumento"));

                empleado.setNombre(
                        rs.getString("EmpleadosNombres"));

                empleado.setContraseña(
                        rs.getString("EmpleadosContraseña"));

                empleado.setLugar(
                        rs.getString("EmpleadosLugar"));

            }

        }catch(Exception e){

            e.printStackTrace();

        }

        return empleado;

    }

}