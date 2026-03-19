package com.empresa.proyectos.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.empresa.proyectos.model.responsable;

@Repository
public class ResponsableRepository {
    
    public String insertarResponsable(responsable responsable){

        String resultado = "No guardado";

        String sql = "INSERT INTO responsable (nombre, email, cargo) values (?,?,?)";

        try(Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

                preparedStatement.setString(1, responsable.getNombre());
                preparedStatement.setString(2, responsable.getEmail());
                preparedStatement.setString(3, responsable.getCargo());

                preparedStatement.executeUpdate();
                resultado = "Guardado";


        }catch(Exception e){
            e.printStackTrace();
        }

        return resultado;

    }

    public List<responsable> mostrarResponsables(){
        String sql = "SELECT * FROM responsable";
        List<responsable> misResponsables = new ArrayList<>();

        try(Connection connection = Conexion.getConnection()){
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while(resultSet.next()){
                responsable responsableActual = new responsable();
                responsableActual.setId(resultSet.getInt("id"));
                responsableActual.setNombre(resultSet.getString("nombre"));
                responsableActual.setEmail(resultSet.getString("email"));
                responsableActual.setCargo(resultSet.getString("cargo"));
                misResponsables.add(responsableActual);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return misResponsables;
    }

     // Eliminar responsable por ID
    public void eliminarResponsablePorId(int id) {
        String sql = "DELETE FROM responsable WHERE id = ?";

        try (Connection conn = Conexion.getConnection()) {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int filasAfectadas = preparedStatement.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Responsable eliminado correctamente");
            } else {
                System.out.println("No se encontró un responsable con el ID especificado");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Buscar responsable por nombre
    public responsable buscarResponsablePorNombre(String nombre) {
        String sql = "SELECT * FROM responsable WHERE nombre = ?";
        responsable responsable = null;

        try (Connection conn = Conexion.getConnection()) {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, nombre);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                responsable = new responsable();
                responsable.setId(resultSet.getInt("id"));
                responsable.setNombre(resultSet.getString("nombre"));
                responsable.setEmail(resultSet.getString("email"));
                responsable.setCargo(resultSet.getString("cargo"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return responsable;
    
   
    }
}