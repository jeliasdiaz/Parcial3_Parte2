package parcial3.Service;

import java.util.PriorityQueue;

import parcial3.Iface.IClasificadorPacientes;
import parcial3.Model.Paciente;
import parcial3.Util.PuntajePacientes;

// Esta clase implementa la interfaz IClasificadorPacientes para clasificar los pacientes según su puntaje 
public class ClasificadorPacientes implements IClasificadorPacientes {

    private PriorityQueue<Paciente> colaPrioridadAlta;
    private PriorityQueue<Paciente> colaPrioridadMedia;
    private PriorityQueue<Paciente> colaPrioridadBaja;

    public ClasificadorPacientes() {
        colaPrioridadAlta = new PriorityQueue<>();
        colaPrioridadMedia = new PriorityQueue<>();
        colaPrioridadBaja = new PriorityQueue<>();
    }

    // Método que clasifica a un paciente y lo añade a la cola correspondiente
    public void clasificarPaciente(Paciente paciente) {
        int puntos = PuntajePacientes.calcularPuntosTotales(paciente);
        paciente.setPuntosPrioridad(puntos);
        if (puntos >= 300) {
            colaPrioridadAlta.add(paciente);
        } else if (puntos >= 150) {
            colaPrioridadMedia.add(paciente);
        } else {
            colaPrioridadBaja.add(paciente);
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
    public void clasificarListaPacientes(java.util.List<Paciente> pacientes) {
        for (Paciente paciente : pacientes) {
            clasificarPaciente(paciente);
        }
    }
}