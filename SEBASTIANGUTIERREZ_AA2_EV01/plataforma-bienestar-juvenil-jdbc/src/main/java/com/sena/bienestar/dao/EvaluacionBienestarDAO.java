package com.sena.bienestar.dao;

import com.sena.bienestar.config.ConexionDB;
import com.sena.bienestar.model.EvaluacionBienestar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de Acceso a Datos (DAO) que implementa las operaciones CRUD completas
 * (Insercion, Consulta, Actualizacion y Eliminacion) utilizando JDBC y PreparedStatement.
 *
 * @author Sebastian Gutierrez - Ficha 3336215
 */
public class EvaluacionBienestarDAO {

    /**
     * INSERCION (CREATE): Registra una nueva evaluacion emocional en la base de datos.
     *
     * @param evaluacion objeto EvaluacionBienestar a persistir
     * @return true si el registro fue insertado exitosamente
     */
    public boolean insertarEvaluacion(EvaluacionBienestar evaluacion) {
        String sqlInsert = "INSERT INTO evaluaciones_bienestar "
                + "(nombre_joven, edad, municipio, estado_animo, nivel_estres, horas_sueno, nivel_riesgo, observaciones) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        evaluacion.calcularNivelRiesgo();

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, evaluacion.getNombreJoven());
            sentencia.setInt(2, evaluacion.getEdad());
            sentencia.setString(3, evaluacion.getMunicipio());
            sentencia.setString(4, evaluacion.getEstadoAnimo());
            sentencia.setInt(5, evaluacion.getNivelEstres());
            sentencia.setInt(6, evaluacion.getHorasSueno());
            sentencia.setString(7, evaluacion.getNivelRiesgo());
            sentencia.setString(8, evaluacion.getObservaciones());

            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas > 0) {
                try (ResultSet llavesGeneradas = sentencia.getGeneratedKeys()) {
                    if (llavesGeneradas.next()) {
                        evaluacion.setId(llavesGeneradas.getInt(1));
                    }
                }
                return true;
            }
        } catch (SQLException ex) {
            System.err.println("Error JDBC al insertar evaluacion: " + ex.getMessage());
        }
        return false;
    }

    /**
     * CONSULTA GENERAL (READ): Obtiene todas las evaluaciones registradas ordenadas por ID descendente.
     *
     * @return lista de evaluaciones almacenadas
     */
    public List<EvaluacionBienestar> consultarTodasLasEvaluaciones() {
        List<EvaluacionBienestar> listaEvaluaciones = new ArrayList<>();
        String sqlSelect = "SELECT id, nombre_joven, edad, municipio, estado_animo, "
                + "nivel_estres, horas_sueno, nivel_riesgo, observaciones "
                + "FROM evaluaciones_bienestar ORDER BY id DESC";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlSelect);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                EvaluacionBienestar evaluacion = mapearResultSet(resultado);
                listaEvaluaciones.add(evaluacion);
            }
        } catch (SQLException ex) {
            System.err.println("Error JDBC al consultar evaluaciones: " + ex.getMessage());
        }
        return listaEvaluaciones;
    }

    /**
     * CONSULTA POR ID (READ): Busca una evaluacion especifica por su identificador unico.
     *
     * @param idEvaluacion identificador del registro
     * @return objeto EvaluacionBienestar encontrado o null si no existe
     */
    public EvaluacionBienestar consultarEvaluacionPorId(int idEvaluacion) {
        String sqlSelectById = "SELECT id, nombre_joven, edad, municipio, estado_animo, "
                + "nivel_estres, horas_sueno, nivel_riesgo, observaciones "
                + "FROM evaluaciones_bienestar WHERE id = ?";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlSelectById)) {

            sentencia.setInt(1, idEvaluacion);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearResultSet(resultado);
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error JDBC al consultar evaluacion por ID: " + ex.getMessage());
        }
        return null;
    }

    /**
     * ACTUALIZACION (UPDATE): Modifica los indicadores emocionales y observaciones de un registro existente.
     *
     * @param evaluacion objeto con los datos actualizados y su ID correspondiente
     * @return true si se actualizo al menos una fila
     */
    public boolean actualizarEvaluacion(EvaluacionBienestar evaluacion) {
        String sqlUpdate = "UPDATE evaluaciones_bienestar SET "
                + "nombre_joven = ?, edad = ?, municipio = ?, estado_animo = ?, "
                + "nivel_estres = ?, horas_sueno = ?, nivel_riesgo = ?, observaciones = ? "
                + "WHERE id = ?";

        evaluacion.calcularNivelRiesgo();

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlUpdate)) {

            sentencia.setString(1, evaluacion.getNombreJoven());
            sentencia.setInt(2, evaluacion.getEdad());
            sentencia.setString(3, evaluacion.getMunicipio());
            sentencia.setString(4, evaluacion.getEstadoAnimo());
            sentencia.setInt(5, evaluacion.getNivelEstres());
            sentencia.setInt(6, evaluacion.getHorasSueno());
            sentencia.setString(7, evaluacion.getNivelRiesgo());
            sentencia.setString(8, evaluacion.getObservaciones());
            sentencia.setInt(9, evaluacion.getId());

            return sentencia.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error JDBC al actualizar evaluacion: " + ex.getMessage());
        }
        return false;
    }

    /**
     * ELIMINACION (DELETE): Elimina un registro de evaluacion de la base de datos por su ID.
     *
     * @param idEvaluacion identificador del registro a eliminar
     * @return true si el registro fue eliminado correctamente
     */
    public boolean eliminarEvaluacion(int idEvaluacion) {
        String sqlDelete = "DELETE FROM evaluaciones_bienestar WHERE id = ?";

        try (Connection conexion = ConexionDB.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sqlDelete)) {

            sentencia.setInt(1, idEvaluacion);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error JDBC al eliminar evaluacion: " + ex.getMessage());
        }
        return false;
    }

    private EvaluacionBienestar mapearResultSet(ResultSet resultado) throws SQLException {
        return new EvaluacionBienestar(
                resultado.getInt("id"),
                resultado.getString("nombre_joven"),
                resultado.getInt("edad"),
                resultado.getString("municipio"),
                resultado.getString("estado_animo"),
                resultado.getInt("nivel_estres"),
                resultado.getInt("horas_sueno"),
                resultado.getString("nivel_riesgo"),
                resultado.getString("observaciones")
        );
    }
}
