package parcial3.Service;

import java.util.List;
import java.util.PriorityQueue;
import parcial3.Iface.IClasificadorPacientes;
import parcial3.Model.Paciente;
import parcial3.Util.PuntajePacientes;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// Esta clase implementa la interfaz IClasificadorPacientes para clasificar los pacientes según su puntaje 
public class ClasificadorPacientes implements IClasificadorPacientes {

    private static final Logger logger = LogManager.getLogger(ClasificadorPacientes.class);

    private PriorityQueue<Paciente> colaPrioridadAlta;
    private PriorityQueue<Paciente> colaPrioridadMedia;
    private PriorityQueue<Paciente> colaPrioridadBaja;

    public ClasificadorPacientes() {
        logger.info("Inicializando ClasificadorPacientes");
        colaPrioridadAlta = new PriorityQueue<>();
        colaPrioridadMedia = new PriorityQueue<>();
        colaPrioridadBaja = new PriorityQueue<>();
        logger.info("Colas de prioridad inicializadas correctamente");
    }

    // Método que clasifica a un paciente y lo añade a la cola correspondiente
    public void clasificarPaciente(Paciente paciente) {
        try {
            if (paciente == null) {
                logger.warn("Intento de clasificar un paciente nulo");
                throw new IllegalArgumentException("El paciente no puede ser nulo");
            }
            int puntos = PuntajePacientes.calcularPuntosTotales(paciente);
            paciente.setPuntosPrioridad(puntos);
            logger.info("Clasificando paciente ID: " + paciente.getId() + ", puntos: " + puntos);
            if (puntos >= 300) {
                colaPrioridadAlta.add(paciente);
                logger.info("Paciente ID: " + paciente.getId() + " añadido a cola de prioridad ALTA");
            } else if (puntos >= 150) {
                colaPrioridadMedia.add(paciente);
                logger.info("Paciente ID: " + paciente.getId() + " añadido a cola de prioridad MEDIA");
            } else {
                colaPrioridadBaja.add(paciente);
                logger.info("Paciente ID: " + paciente.getId() + " añadido a cola de prioridad BAJA");
            }
        } catch (IllegalArgumentException e) {
            logger.warn("Error al clasificar paciente: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.warn("Excepción inesperada al clasificar paciente", e);
            throw new RuntimeException("Error inesperado al clasificar paciente", e);
        }
    }

    public PriorityQueue<Paciente> getColaPrioridadAlta() {
        return colaPrioridadAlta;
    }

    public PriorityQueue<Paciente> getColaPrioridadMedia() {
        return colaPrioridadMedia;
    }

    public PriorityQueue<Paciente> getColaPrioridadBaja() {
        return colaPrioridadBaja;
    }

    public boolean hayPacientesEnEspera() {
        return !colaPrioridadAlta.isEmpty() || !colaPrioridadMedia.isEmpty() || !colaPrioridadBaja.isEmpty();
    }

    public int getTotalPacientesEnEspera() {
        return colaPrioridadAlta.size() + colaPrioridadMedia.size() + colaPrioridadBaja.size();
    }

    // Método que recorre la lista de pacientes y los clasifica
    public void clasificarListaPacientes(List<Paciente> pacientes) {
        try {
            if (pacientes == null) {
                logger.warn("Lista de pacientes nula al intentar clasificar");
                throw new IllegalArgumentException("La lista de pacientes no puede ser nula");
            }
            logger.info("Clasificando lista de pacientes: " + pacientes.size());
            for (Paciente paciente : pacientes) {
                clasificarPaciente(paciente);
            }
            logger.info("Clasificación de lista de pacientes completada");
        } catch (IllegalArgumentException e) {
            logger.warn("Error al clasificar lista de pacientes: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.warn("Excepción generica al clasificar lista de pacientes", e);
            throw new RuntimeException("Error generico al clasificar lista de pacientes", e);
        }
    }
}