package com.app.JAGGprjapp.dao;
import com.app.JAGGprjapp.models.PersonasJAGG;

import java.sql.*;
import java.util.ArrayList;

public class PersonasDAO {
    private Connection conn;

    private void conectaBD(){
        this.conn = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.conn = DriverManager.getConnection("jdbc:mysql://localhost/personasJAGG", "root", "1234");

        }catch (ClassNotFoundException | SQLException ex){
            System.out.println("Error" + ex.toString());
        }
    }
    public ArrayList<PersonasJAGG> listadoPersonas(){
        ArrayList<PersonasJAGG> listado=null;
        PersonasJAGG persona;
        Statement stmt;
        ResultSet rs;
        String sql = "SELECT id_persona, identificacion, nombres, apellidos, correo, ficha FROM personasJAGG";

        conectaBD();

        try{
            stmt = this.conn.createStatement();
            rs = stmt.executeQuery(sql);
            listado = new ArrayList<>();

            while (rs.next()){
                persona = new PersonasJAGG(rs.getString("identificacion"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("correo"),
                        rs.getInt("ficha")
                );
                persona.setIdPersona(rs.getInt("id_persona"));
                listado.add(persona);
            }
            rs.close();
            stmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }

        return listado;
    }
    public PersonasJAGG consultarPersona(int idPersona){
        PersonasJAGG persona = null;
        PreparedStatement psmt;
        ResultSet rs;
        String sql = "SELECT id_persona, identificacion, nombres, apellidos, correo, ficha FROM personasJAGG WHERE id_persona = ?";

        conectaBD();

        try{
            psmt = this.conn.prepareStatement(sql);
            psmt.setInt(1, idPersona);
            rs = psmt.executeQuery();

            if (rs.next()){
                persona = new PersonasJAGG(rs.getString("identificacion"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("correo"),
                        rs.getInt("ficha"));
                persona.setIdPersona(rs.getInt("id_persona"));

            }
            rs.close();
            psmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return persona;
    }

    public int crearPersona(PersonasJAGG persona){
        int insertado = 0;
        PreparedStatement pstmt;
        String sql = "INSERT INTO personasJAGG (identificacion, nombres, apellidos, correo, ficha) VALUES(?, ?, ?, ?, ?)";

        conectaBD();

        try{
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, persona.getIdentificacion());
            pstmt.setString(2, persona.getNombres());
            pstmt.setString(3, persona.getApellidos());
            pstmt.setString(4, persona.getCorreo());
            pstmt.setInt(5, persona.getFicha());

            insertado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();


        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return insertado;
    }
    public int actualizarPersona(PersonasJAGG persona) {
        int actualizado = 0;
        PreparedStatement pstmt;
        String sql = "UPDATE personasJAGG SET identificacion = ?, nombres = ?, apellidos = ?, correo = ?, ficha = ? WHERE id_persona = ?";

        conectaBD();
        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, persona.getIdentificacion());
            pstmt.setString(2, persona.getNombres());
            pstmt.setString(3, persona.getApellidos());
            pstmt.setString(4, persona.getCorreo());
            pstmt.setInt(5, persona.getFicha());
            pstmt.setInt(6, persona.getIdPersona());

            actualizado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        } catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }
        return actualizado;
    }

    public int eliminarPersona(int IdPersona){
        int eliminado = 0;
        PreparedStatement pstmt;
        String sql = "DELETE FROM personasJAGG WHERE id_persona = ?";
        conectaBD();

        try{
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setInt(1,IdPersona);
            eliminado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        }catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }

        return eliminado;
    }
}
