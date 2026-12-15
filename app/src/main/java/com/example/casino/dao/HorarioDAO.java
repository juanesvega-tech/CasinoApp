package com.example.casino.dao;

import com.example.casino.conexion.ConexionSQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Calendar;

public class HorarioDAO {

    public boolean horarioPermitido(int tipoId) {

        try {

            Connection cn = new ConexionSQL().getConnection();

            Calendar calendar = Calendar.getInstance();

            int dia;

            switch (calendar.get(Calendar.DAY_OF_WEEK)) {

                case Calendar.MONDAY:
                    dia = 1;
                    break;

                case Calendar.TUESDAY:
                    dia = 2;
                    break;

                case Calendar.WEDNESDAY:
                    dia = 3;
                    break;

                case Calendar.THURSDAY:
                    dia = 4;
                    break;

                case Calendar.FRIDAY:
                    dia = 5;
                    break;

                case Calendar.SATURDAY:
                    dia = 6;
                    break;

                default:
                    dia = 7; // Domingo
            }

            String sql =
                    "SELECT 1 " +
                            "FROM Horario " +
                            "WHERE HorarioDia = ? " +
                            "AND HorarioTipoComida = ? " +
                            "AND CAST(GETDATE() AS TIME) BETWEEN HorarioInicial AND HorarioFinal";

            PreparedStatement ps = cn.prepareStatement(sql);

            ps.setInt(1, dia);
            ps.setInt(2, tipoId);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

}