package com.sena.bienestar.app;

import com.sena.bienestar.dao.EvaluacionBienestarDAO;
import com.sena.bienestar.model.EvaluacionBienestar;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal de ejecucion para probar las operaciones CRUD via JDBC
 * del modulo de Monitoreo de Bienestar Juvenil.
 *
 * @author Sebastian Gutierrez - Ficha 3336215
 */
public class PrincipalBienestarJDBC {

    private static final EvaluacionBienestarDAO evaluacionDao = new EvaluacionBienestarDAO();
    private static final Scanner entradaConsola = new Scanner(System.in);

    public static void main(String[] args) {
        int opcionSeleccionada;

        do {
            mostrarMenuPrincipal();
            opcionSeleccionada = leerEntero("Seleccione una opcion: ");

            switch (opcionSeleccionada) {
                case 1 -> registrarNuevaEvaluacion();
                case 2 -> listarEvaluaciones();
                case 3 -> buscarEvaluacionPorId();
                case 4 -> actualizarEvaluacionExistente();
                case 5 -> eliminarEvaluacionPorId();
                case 0 -> System.out.println("Saliendo del sistema de monitoreo JDBC...");
                default -> System.out.println("Opcion no valida. Intente nuevamente.");
            }
        } while (opcionSeleccionada != 0);
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("
==============================================================");
        System.out.println("  PLATAFORMA DE MONITOREO DE BIENESTAR JUVENIL - MODULO JDBC");
        System.out.println("  Aprendiz: Sebastian Gutierrez | Ficha: 3336215");
        System.out.println("==============================================================");
        System.out.println("1. Insertar nueva evaluacion emocional (INSERT)");
        System.out.println("2. Consultar todas las evaluaciones (SELECT)");
        System.out.println("3. Consultar evaluacion por ID (SELECT WHERE)");
        System.out.println("4. Actualizar evaluacion existente (UPDATE)");
        System.out.println("5. Eliminar evaluacion por ID (DELETE)");
        System.out.println("0. Salir");
        System.out.println("--------------------------------------------------------------");
    }

    private static void registrarNuevaEvaluacion() {
        System.out.println("
--- REGISTRO DE NUEVA EVALUACION ---");
        System.out.print("Nombre completo del joven: ");
        String nombreJoven = entradaConsola.nextLine();

        int edad = leerEntero("Edad (12 a 28): ");

        System.out.print("Municipio: ");
        String municipio = entradaConsola.nextLine();

        System.out.print("Estado de animo (Motivado / Estresado / Agotado / Ansioso / Triste): ");
        String estadoAnimo = entradaConsola.nextLine();

        int nivelEstres = leerEntero("Nivel de estres (1 a 10): ");
        int horasSueno = leerEntero("Horas promedio de sueno: ");

        System.out.print("Observaciones: ");
        String observaciones = entradaConsola.nextLine();

        EvaluacionBienestar nuevaEvaluacion = new EvaluacionBienestar(
                nombreJoven, edad, municipio, estadoAnimo, nivelEstres, horasSueno, observaciones
        );

        if (evaluacionDao.insertarEvaluacion(nuevaEvaluacion)) {
            System.out.println("Registro insertado correctamente con ID #" + nuevaEvaluacion.getId()
                    + " | Nivel de riesgo calculado: " + nuevaEvaluacion.getNivelRiesgo());
        } else {
            System.out.println("No fue posible insertar el registro. Verifique la conexion a MySQL.");
        }
    }

    private static void listarEvaluaciones() {
        System.out.println("
--- LISTADO DE EVALUACIONES REGISTRADAS ---");
        List<EvaluacionBienestar> evaluaciones = evaluacionDao.consultarTodasLasEvaluaciones();
        if (evaluaciones.isEmpty()) {
            System.out.println("No hay registros disponibles en la base de datos.");
            return;
        }
        for (EvaluacionBienestar evaluacion : evaluaciones) {
            System.out.println(evaluacion);
        }
    }

    private static void buscarEvaluacionPorId() {
        int idBuscado = leerEntero("
Ingrese el ID de la evaluacion a consultar: ");
        EvaluacionBienestar evaluacion = evaluacionDao.consultarEvaluacionPorId(idBuscado);
        if (evaluacion != null) {
            System.out.println("Registro encontrado:
" + evaluacion);
        } else {
            System.out.println("No se encontro ninguna evaluacion con el ID #" + idBuscado);
        }
    }

    private static void actualizarEvaluacionExistente() {
        int idActualizar = leerEntero("
Ingrese el ID de la evaluacion a actualizar: ");
        EvaluacionBienestar existente = evaluacionDao.consultarEvaluacionPorId(idActualizar);

        if (existente == null) {
            System.out.println("No existe una evaluacion con el ID #" + idActualizar);
            return;
        }

        System.out.println("Registro actual: " + existente);
        System.out.print("Nuevo nombre (" + existente.getNombreJoven() + "): ");
        String nombre = entradaConsola.nextLine();
        if (!nombre.isBlank()) existente.setNombreJoven(nombre);

        int edad = leerEntero("Nueva edad: ");
        existente.setEdad(edad);

        System.out.print("Nuevo municipio (" + existente.getMunicipio() + "): ");
        String municipio = entradaConsola.nextLine();
        if (!municipio.isBlank()) existente.setMunicipio(municipio);

        System.out.print("Nuevo estado de animo (" + existente.getEstadoAnimo() + "): ");
        String animo = entradaConsola.nextLine();
        if (!animo.isBlank()) existente.setEstadoAnimo(animo);

        existente.setNivelEstres(leerEntero("Nuevo nivel de estres (1-10): "));
        existente.setHorasSueno(leerEntero("Nuevas horas de sueno: "));

        System.out.print("Nuevas observaciones: ");
        String observaciones = entradaConsola.nextLine();
        if (!observaciones.isBlank()) existente.setObservaciones(observaciones);

        if (evaluacionDao.actualizarEvaluacion(existente)) {
            System.out.println("Evaluacion actualizada exitosamente. Nuevo riesgo: " + existente.getNivelRiesgo());
        } else {
            System.out.println("Error al actualizar el registro.");
        }
    }

    private static void eliminarEvaluacionPorId() {
        int idEliminar = leerEntero("
Ingrese el ID de la evaluacion a eliminar: ");
        if (evaluacionDao.eliminarEvaluacion(idEliminar)) {
            System.out.println("Evaluacion con ID #" + idEliminar + " eliminada correctamente.");
        } else {
            System.out.println("No se pudo eliminar el registro (verifique que el ID exista).");
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(entradaConsola.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Por favor ingrese un valor numerico entero valido.");
            }
        }
    }
}
