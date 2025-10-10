package parcial3.Util;

import parcial3.Model.Paciente;
import java.util.List;

// Esta clase define un objeto que tiene por objetivo almacenar los resultados de la simulación,
// esto nos permite trabajar más fácil con los datos obtenidos del método simular
public class ResultadoSimulacion {

    private  List<Paciente> pacientesAtendidos;
    private List<Long> tiemposEspera;
    private int atendidosAlta;
    private int atendidosMedia;
    private int atendidosBaja;

    public ResultadoSimulacion(List<Paciente> pacientesAtendidos, List<Long> tiemposEspera, int alta, int media, int baja) {
        this.pacientesAtendidos = pacientesAtendidos;
        this.tiemposEspera = tiemposEspera;
        this.atendidosAlta = alta;
        this.atendidosMedia = media;
        this.atendidosBaja = baja;

    }

    public List<Paciente> getPacientesAtendidos() {
        return pacientesAtendidos;
    }

    public List<Long> getTiemposEspera() {
        return tiemposEspera;
    }

    public int getAtendidosAlta() {
        return atendidosAlta;
    }

    public int getAtendidosMedia() {
        return atendidosMedia;
    }
    
    public int getAtendidosBaja() {
        return atendidosBaja;
    }
}
