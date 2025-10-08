package parcial3.Iface;

import java.util.PriorityQueue;

import parcial3.Model.Paciente;

// Esta interfaz define los métodos que debe implementar un clasificador de pacientes
public interface IClasificadorPacientes {

    void clasificarPaciente(Paciente paciente);

    boolean hayPacientesEnEspera();

    int getTotalPacientesEnEspera();
}
