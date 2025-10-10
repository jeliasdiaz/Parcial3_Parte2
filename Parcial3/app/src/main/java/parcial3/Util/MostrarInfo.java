package parcial3.Util;

import parcial3.Model.Paciente;
import parcial3.Service.ClasificadorPacientes;
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// Esta clase tiene por objetivo mostrar la información de colas, de desencolamiento y estadisticas para generar un reporte
public class MostrarInfo {

    private static final Logger logger = LogManager.getLogger(MostrarInfo.class);

    // Método que devuelve el estado de las colas en el momento de la llamada
    public static String mostrarEstadoColas(ClasificadorPacientes clasificador) {
        try {
            if (clasificador == null) {
                logger.warn("Clasificador nulo recibido");
                throw new IllegalArgumentException("El clasificador no puede ser nulo");
            }
            StringBuilder textoEstadoColas = new StringBuilder();
            textoEstadoColas.append("ESTADO DE LAS COLAS\n");
            textoEstadoColas.append(mostrarCola(clasificador.getColaPrioridadAlta()));
            textoEstadoColas.append(mostrarCola(clasificador.getColaPrioridadMedia()));
            textoEstadoColas.append(mostrarCola(clasificador.getColaPrioridadBaja()));
            logger.info("Estado de colas mostrado correctamente");
            return textoEstadoColas.toString();

        } catch (IllegalArgumentException e) {
            logger.warn("Error al mostrar estado de colas: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.warn("Excepción generica al mostrar estado de colas", e);
            throw new RuntimeException("Error generico al mostrar estado de colas", e);
        }
    }

    // Método que devuelve un string con la información de una cola dada
    public static String mostrarCola(PriorityQueue<Paciente> cola) {
        try {
            if (cola == null) {
                logger.warn("La cola recibida es nula");
                throw new IllegalArgumentException("La cola no puede ser nula");
            }
            StringBuilder textoCola = new StringBuilder();
            List<Paciente> pacientes = new ArrayList<>(cola);
            String dolenciasTexto;
            if (pacientes.isEmpty()) {
                textoCola.append("Cola vacía\n");
            } else {
                for (Paciente paciente : pacientes) {
                    dolenciasTexto = concatenarTexto(paciente.getDolencias());
                    textoCola.append("ID: " + paciente.getId()
                            + " | Edad: " + paciente.getEdad()
                            + " | Dolor: " + paciente.getNivelDolor()
                            + " | Dolencias: " + dolenciasTexto + "\n");
                }
            }
            textoCola.append("\n");
            logger.info("Cola mostrada correctamente");
            return textoCola.toString();
        } catch (IllegalArgumentException e) {
            logger.warn("Error de validación al mostrar cola: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.warn("Excepción inesperada al mostrar cola", e);
            throw new RuntimeException("Error inesperado al mostrar cola", e);
        }
    }

    // Método que muestra la información de la simulación usando el objeto
    // ResultadoSimulacion
    public static String mostrarSimulacion(ResultadoSimulacion resultado) {
        try {
            if (resultado == null) {
                logger.warn("El resultado de simulación recibido es nulo");
                throw new IllegalArgumentException("El resultado de simulación no puede ser nulo");
            }
            StringBuilder textoSimulacion = new StringBuilder();
            textoSimulacion.append("SIMULACION\n");
            List<Paciente> pacientesAtendidos = resultado.getPacientesAtendidos();
            List<Long> tiemposEspera = resultado.getTiemposEspera();
            int pacientesAtendidosAlta = resultado.getAtendidosAlta();
            int pacientesAtendidosMedia = resultado.getAtendidosMedia();
            int pacientesAtendidosBaja = resultado.getAtendidosBaja();
            Paciente paciente;
            String prioridad;
            int puntos;
            for (int i = 0; i < pacientesAtendidos.size(); i++) {
                paciente = pacientesAtendidos.get(i);
                prioridad = "";
                puntos = paciente.getPuntosPrioridad();
                if (puntos >= 8) {
                    prioridad = "ALTA";
                } else if (puntos >= 5) {
                    prioridad = "MEDIA";
                } else {
                    prioridad = "BAJA";
                }
                textoSimulacion.append(mostrarAtencion(paciente, prioridad));
            }
            textoSimulacion.append(
                    mostrarEstadisticas(pacientesAtendidosAlta, pacientesAtendidosMedia, pacientesAtendidosBaja));

            // Para tener al paciente con mayor tiempo de espera
            if (!pacientesAtendidos.isEmpty()) {
                long tiempoEsperaMaximo = -1;
                Paciente pacienteMaximo = null;
                double segundos;
                for (int i = 0; i < pacientesAtendidos.size(); i++) {
                    if (tiemposEspera.get(i) > tiempoEsperaMaximo) {
                        tiempoEsperaMaximo = tiemposEspera.get(i);
                        pacienteMaximo = pacientesAtendidos.get(i);
                    }
                }
                if (pacienteMaximo != null) {
                    textoSimulacion.append("Paciente con mayor tiempo de espera:\n");
                    segundos = ((int) (tiempoEsperaMaximo / 10.0)) / 100.0;
                    textoSimulacion.append("ID: " + pacienteMaximo.getId()
                            + " | Edad: " + pacienteMaximo.getEdad()
                            + " | Espera: " + segundos + " segundos\n");
                }
            }
            logger.info("Simulación mostrada correctamente");
            return textoSimulacion.toString();

        } catch (IllegalArgumentException e) {
            logger.warn("Error de validación al mostrar simulación: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.warn("Excepción generica al mostrar simulación", e);
            throw new RuntimeException("Error generico al mostrar simulación", e);
        }
    }

    // Método que muestra la información de un paciente atendido
    private static String mostrarAtencion(Paciente paciente, String prioridad) {
        StringBuilder textoAtencion = new StringBuilder();

        textoAtencion.append("Atendiendo paciente " + paciente.getId() + "\n");
        textoAtencion.append("  Dolencias: " + concatenarTexto(paciente.getDolencias()) + "\n");
        textoAtencion.append("  Antecedentes: " + concatenarTexto(paciente.getAntecedentes()) + "\n");
        textoAtencion.append("  Factores sociales: " + concatenarTexto(paciente.getFactoresSociales()) + "\n");

        textoAtencion.append("\n");
        return textoAtencion.toString();
    }

    // Método que resume la simulación mostrando estadísticas finales
    private static String mostrarEstadisticas(int alta, int media, int baja) {

        StringBuilder textoEstadisticas = new StringBuilder();

        int totalAtendidos = alta + media + baja;
        textoEstadisticas.append("ESTADÍSTICAS FINALES\n");
        textoEstadisticas
                .append("Total: " + totalAtendidos + " | Alta: " + alta + ", Media: " + media + ", Baja: " + baja
                        + "\n");
        return textoEstadisticas.toString();
    }

    // Método auxiliar para poder construir un String con los elementos de una lista
    private static String concatenarTexto(List<String> lista) {

        StringBuilder textoConcatenado = new StringBuilder();

        for (int i = 0; i < lista.size(); i++) {
            textoConcatenado.append(lista.get(i));

            if (i < lista.size() - 1) {
                textoConcatenado.append(", ");
            }
        }
        return textoConcatenado.toString();
    }
}