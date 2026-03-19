package com.empresa.proyectos.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.empresa.proyectos.model.tarea;

public class TareaRepository {
    
    public String insertarTarea(tarea tarea){

        String resultado = "No guardado";

        String sql = "INSERT INTO tarea (nombre, descripcion, estado) values (?,?,?)";

        try(Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

                preparedStatement.setString(1, tarea.getNombre());
                preparedStatement.setString(2, tarea.getDescripcion());
                preparedStatement.setString(3, tarea.getEstado());

                preparedStatement.executeUpdate();
                resultado = "Guardado";


        }catch(Exception e){
            e.printStackTrace();
        }

        return resultado;

    }

    public List<tarea> mostrarTareas(){
        String sql = "SELECT * FROM tarea";
        List<tarea> misTareas = new ArrayList<>();

        try(Connection connection = Conexion.getConnection()){
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while(resultSet.next()){
                tarea tareaActual = new tarea();
                tareaActual.setId(resultSet.getInt("id"));
                tareaActual.setNombre(resultSet.getString("nombre"));
                tareaActual.setDescripcion(resultSet.getString("descripcion"));
                tareaActual.setEstado(resultSet.getString("estado"));
                misTareas.add(tareaActual);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return misTareas;
    }

     // Eliminar tarea por ID
    public void eliminarTareaPorId(int id) {
        String sql = "DELETE FROM tarea WHERE id = ?";

        try (Connection conn = Conexion.getConnection()) {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int filasAfectadas = preparedStatement.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Tarea eliminada correctamente");
            } else {
                System.out.println("No se encontró una tarea con el ID especificado");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Buscar tarea por nombre
    public tarea buscarTareaPorNombre(String nombre) {
        String sql = "SELECT * FROM tarea WHERE nombre = ?";
        tarea tarea = null;

        try (Connection conn = Conexion.getConnection()) {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, nombre);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                tarea = new tarea();
                tarea.setId(resultSet.getInt("id"));
                tarea.setNombre(resultSet.getString("nombre"));
                tarea.setDescripcion(resultSet.getString("descripcion"));
                tarea.setEstado(resultSet.getString("estado"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return tarea;
    
    }
    }


