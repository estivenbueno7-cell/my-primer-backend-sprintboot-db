package com.empresa.proyectos.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;
import com.empresa.proyectos.dto.ProyectoDetalle;
import com.empresa.proyectos.model.Proyecto;

@Repository
public class ProyectoRepository {
    
    public String insertarProyecto(Proyecto proyecto){

        String resultado = "No guardado";

        String sql = "INSERT INTO proyectos (nombre, descripcion, fecha_inicio, fecha_fin) values (?,?,?,?)";

        try(Connection connection = Conexion.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

                preparedStatement.setString(1, proyecto.getNombre());
                preparedStatement.setString(2, proyecto.getDescripcion());
                preparedStatement.setDate(3, proyecto.getFecha_inicio());
                preparedStatement.setDate(4, proyecto.getFecha_fin());

                preparedStatement.executeUpdate();
                resultado = "Guardado";


        }catch(Exception e){
            e.printStackTrace();
        }

        return resultado;

    }

    public List<Proyecto> mostrarProyectos(){
        String sql = "SELECT * FROM proyectos";
        List<Proyecto> misProyectos = new ArrayList<>();

        try(Connection connection = Conexion.getConnection()){
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while(resultSet.next()){
                Proyecto proyectoActual = new Proyecto();
                proyectoActual.setId(resultSet.getInt("id"));
                proyectoActual.setNombre(resultSet.getString("nombre"));
                proyectoActual.setDescripcion(resultSet.getString("descripcion"));
                proyectoActual.setFecha_inicio(resultSet.getDate("fecha_inicio"));
                proyectoActual.setFecha_fin(resultSet.getDate("fecha_fin"));
                misProyectos.add(proyectoActual);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        return misProyectos;
    }

    
     // Eliminar proyecto por ID 
    public void eliminarProyectoPorId(int id) {
        String sql = "DELETE FROM proyectos WHERE id = ?";

        try (Connection conn = Conexion.getConnection()) {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int filasAfectadas = preparedStatement.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Proyecto eliminado correctamente");
            } else {
                System.out.println("No se encontró un proyecto con el ID especificado");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Buscar proyecto por nombre 
    public Proyecto buscarProyectoPorNombre(String nombre) {
        String sql = "SELECT * FROM proyectos WHERE nombre = ?";
        Proyecto proyecto = null;

        try (Connection conn = Conexion.getConnection()) {
            PreparedStatement preparedStatement = conn.prepareStatement(sql);
            preparedStatement.setString(1, nombre);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                proyecto = new Proyecto();
                proyecto.setId(resultSet.getInt("id"));
                proyecto.setNombre(resultSet.getString("nombre"));
                proyecto.setDescripcion(resultSet.getString("descripcion"));
                proyecto.setFecha_inicio(resultSet.getDate("fecha_inicio"));
                proyecto.setFecha_fin(resultSet.getDate("fecha_fin"));

                return proyecto;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return proyecto;
    }
    public List<ProyectoDetalle> obtenerDetalles() {

    List<ProyectoDetalle> lista = new ArrayList<>();

    String sql = "SELECT p.nombre AS proyecto, t.nombre AS tarea, r.nombre AS responsable " +
                 "FROM proyectos p " +
                 "JOIN tareas t ON p.id = t.proyecto_id " +
                 "JOIN tarea_responsable tr ON t.id = tr.tarea_id " +
                 "JOIN responsables r ON r.id = tr.responsable_id";

    try (Connection conn = Conexion.getConnection();
         Statement st = conn.createStatement();
         ResultSet rs = st.executeQuery(sql)) {

        while (rs.next()) {
            ProyectoDetalle detalle = new ProyectoDetalle();

            detalle.setProyecto(rs.getString("proyecto"));
            detalle.setTarea(rs.getString("tarea"));
            detalle.setResponsable(rs.getString("responsable"));

            lista.add(detalle);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
}
}

