package parcial3.Service;

import parcial3.Model.Paciente;
import java.util.ArrayList;
import java.util.List;
import parcial3.Util.ResultadoSimulacion;

// Clase que desencola las colas de pacientes clasificados y simulando el proceso de atención con el ciclo 3-2-1
public class DesencolarColas {

    public static ResultadoSimulacion simular(ClasificadorPacientes clasificador) {

        int pacientesAtendidosAlta = 0;
        int pacientesAtendidosMedia = 0;
        int pacientesAtendidosBaja = 0;

        List<Paciente> pacientesAtendidos = new ArrayList<>();
        List<Long> tiemposEspera = new ArrayList<>();

        int totalTurnos = 6; // Total de turnos por ciclo 3 para alta, 2 para media, 1 para baja
        int alta;
        int media;
        int baja;
        int sumaEspacios;
        int turnosPorAsignar;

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
            }

            for (int i = 0; i < media && !clasificador.getColaPrioridadMedia().isEmpty(); i++) {
                paciente = clasificador.getColaPrioridadMedia().poll();
                pacientesAtendidosMedia++;
                pacientesAtendidos.add(paciente);
                tiemposEspera.add(System.currentTimeMillis() - paciente.getTiempoIngreso());
            }

            for (int i = 0; i < baja && !clasificador.getColaPrioridadBaja().isEmpty(); i++) {
                paciente = clasificador.getColaPrioridadBaja().poll();
                pacientesAtendidosBaja++;
                pacientesAtendidos.add(paciente);
                tiemposEspera.add(System.currentTimeMillis() - paciente.getTiempoIngreso());
            }
        }
        return new ResultadoSimulacion(pacientesAtendidos, tiemposEspera, pacientesAtendidosAlta,
                pacientesAtendidosMedia, pacientesAtendidosBaja);
    }
}
