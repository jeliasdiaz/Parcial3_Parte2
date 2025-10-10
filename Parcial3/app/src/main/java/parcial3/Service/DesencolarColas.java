package parcial3.Service;

import parcial3.Model.Paciente;
import java.util.ArrayList;
import java.util.List;
import parcial3.Util.ResultadoSimulacion;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// Clase que desencola las colas de pacientes clasificados y simulando el proceso de atención con el ciclo 3-2-1
public class DesencolarColas {

    private static final Logger logger = LogManager.getLogger(DesencolarColas.class);

    public static ResultadoSimulacion simular(ClasificadorPacientes clasificador) {
        try {
            if (clasificador == null) {
                logger.warn("El clasificador recibido es nulo");
                throw new IllegalArgumentException("El clasificador no puede ser nulo");
            }
            int pacientesAtendidosAlta = 0;
            int pacientesAtendidosMedia = 0;
            int pacientesAtendidosBaja = 0;

            List<Paciente> pacientesAtendidos = new ArrayList<>();
            List<Long> tiemposEspera = new ArrayList<>(); // Se usa long por el tiempo que trabajamos con CurrentTimeMillis

            int totalTurnos = 6; // Total de turnos por ciclo 3 para alta, 2 para media, 1 para baja
            int alta;
            int media;
            int baja;
            int sumaEspacios;
            int turnosPorAsignar;

            logger.info("Iniciando desencolamiento");
            // Desencolamos las colas siguiendo el ciclo 3-2-1
            while (clasificador.hayPacientesEnEspera()) {
                // Definimos los turnos por prioridad
                alta = 0;
                media = 0;
                baja = 0;
                if (!clasificador.getColaPrioridadAlta().isEmpty()) {
                    alta = 3;
                }
                if (!clasificador.getColaPrioridadMedia().isEmpty()) {
                    media = 2;
                }
                if (!clasificador.getColaPrioridadBaja().isEmpty()) {
                    baja = 1;
                }
                sumaEspacios = alta + media + baja;

                // Asignamos turnos adicionales si hay espacios disponibles
                if (sumaEspacios < totalTurnos && sumaEspacios > 0) {
                    turnosPorAsignar = totalTurnos - sumaEspacios;
                    if (alta > 0) {
                        alta += (int) Math.round(turnosPorAsignar * (3.0 / 6));
                    }
                    if (media > 0) {
                        media += (int) Math.round(turnosPorAsignar * (2.0 / 6));
                    }
                    if (baja > 0) {
                        baja += (int) Math.round(turnosPorAsignar * (1.0 / 6));
                    }
                }

                Paciente paciente = null;

                // Se desencola cada cola según el ciclo 3-2-1 con los turnos asignados
                for (int i = 0; i < alta && !clasificador.getColaPrioridadAlta().isEmpty(); i++) {
                    paciente = clasificador.getColaPrioridadAlta().poll();
                    pacientesAtendidosAlta++;
                    pacientesAtendidos.add(paciente);
                    tiemposEspera.add(System.currentTimeMillis() - paciente.getTiempoIngreso());
                    logger.info(
                            "Paciente atendido de prioridad ALTA: " + paciente.getId());
                }

                for (int i = 0; i < media && !clasificador.getColaPrioridadMedia().isEmpty(); i++) {
                    paciente = clasificador.getColaPrioridadMedia().poll();
                    pacientesAtendidosMedia++;
                    pacientesAtendidos.add(paciente);
                    tiemposEspera.add(System.currentTimeMillis() - paciente.getTiempoIngreso());
                    logger.info(
                            "Paciente atendido de prioridad MEDIA: " + paciente.getId());
                }

                for (int i = 0; i < baja && !clasificador.getColaPrioridadBaja().isEmpty(); i++) {
                    paciente = clasificador.getColaPrioridadBaja().poll();
                    pacientesAtendidosBaja++;
                    pacientesAtendidos.add(paciente);
                    tiemposEspera.add(System.currentTimeMillis() - paciente.getTiempoIngreso());
                    logger.info(
                            "Paciente atendido de prioridad BAJA: " + paciente.getId());
                }
            }
            logger.info("Simulación finalizada. Atendidos alta: " + pacientesAtendidosAlta + ", media: "
                    + pacientesAtendidosMedia + ", baja: " + pacientesAtendidosBaja);

            // Retorna un objeto ResultadoSimulacion con los datos obtenidos
            return new ResultadoSimulacion(pacientesAtendidos, tiemposEspera, pacientesAtendidosAlta,
                    pacientesAtendidosMedia, pacientesAtendidosBaja);

        } catch (IllegalArgumentException e) {
            logger.warn("Error de validación en simulación: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            logger.warn("Excepción generica en simulación de desencolado", e);
            throw new RuntimeException("Error generico en simulación de desencolado", e);
        }
    }
}
