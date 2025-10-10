package parcial3.Model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;

// Clase que define a un paciente
public class Paciente implements Comparable<Paciente> {

    private final static Logger logger = LogManager.getLogger(Paciente.class);
    private String id;
    private int edad;
    private List<String> antecedentes;
    private List<String> dolencias;
    private SignosVitales signosVitales;
    private int nivelDolor;
    private List<String> factoresSociales;
    private int puntosPrioridad;
    private long tiempoIngreso;

    public Paciente(String id, int edad, List<String> antecedentes, List<String> dolencias, SignosVitales signosVitales,
            int nivelDolor, List<String> factoresSociales) {
        logger.info("Creando paciente con ID: " + id);
        try {
            if (id == null || id.isEmpty()) {
                logger.warn("ID de paciente nulo o vacío");
                throw new IllegalArgumentException("El ID del paciente no puede ser nulo o vacío");
            }
            if (edad < 0 || edad > 130) {
                logger.warn("Edad fuera de rango: " + edad);
                throw new IllegalArgumentException("La edad debe estar entre 0 y 130 años");
            }
            if (signosVitales == null) {
                logger.warn("Signos vitales nulos");
                throw new IllegalArgumentException("Los signos vitales no pueden ser nulos");
            }
            if (nivelDolor < 0 || nivelDolor > 10) {
                logger.warn("Nivel de dolor fuera de rango: " + nivelDolor);
                throw new IllegalArgumentException("El nivel de dolor debe estar entre 0 y 10");
            }
        
            this.id = id;
            this.edad = edad;
            this.antecedentes = antecedentes;
            this.dolencias = dolencias;
            this.signosVitales = signosVitales;
            this.nivelDolor = nivelDolor;
            this.factoresSociales = factoresSociales;
            this.tiempoIngreso = System.currentTimeMillis();
            
            logger.info("Paciente creado creado exitosamente: " + id);

        } catch (IllegalArgumentException e) {
            logger.warn("Error al crear paciente: " + e.getMessage());
            throw e;
        //Para cubrir excepciones genericas
        } catch (Exception e) {
            logger.warn("Excepción generica al crear paciente", e);
            throw new RuntimeException("Error generico al crear paciente", e);
        }
    }

    public long getTiempoIngreso() {
        return tiempoIngreso;
    }

    public void setTiempoIngreso(long tiempoIngreso) {
        this.tiempoIngreso = tiempoIngreso;
    }

    public String getId() {
        return id;
    }

    public int getEdad() {
        return edad;
    }

    public List<String> getAntecedentes() {
        return antecedentes;
    }

    public List<String> getDolencias() {
        return dolencias;
    }

    public SignosVitales getSignosVitales() {
        return signosVitales;
    }

    public int getNivelDolor() {
        return nivelDolor;
    }

    public List<String> getFactoresSociales() {
        return factoresSociales;
    }

    public int getPuntosPrioridad() {
        return puntosPrioridad;
    }

    public void setPuntosPrioridad(int puntosPrioridad) {
        this.puntosPrioridad = puntosPrioridad;
    }

    // Con este método vamos a definir un comportamiento con el cual las colas de
    // prioridad
    // van a ordenar a los pacientes
    @Override
    public int compareTo(Paciente otroPaciente) {
        int comparacionPrioridad = Integer.compare(otroPaciente.getPuntosPrioridad(), this.getPuntosPrioridad());
        if (comparacionPrioridad != 0) {
            return comparacionPrioridad;
        }
        comparacionPrioridad = Integer.compare(otroPaciente.getEdad(), this.getEdad()); // Si los puntos estan empatados, se define por la edad
        return comparacionPrioridad;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "id='" + id + '\'' +
                ", edad=" + edad +
                ", antecedentes=" + antecedentes +
                ", dolencias=" + dolencias +
                ", signosVitales=" + signosVitales +
                ", nivelDolor=" + nivelDolor +
                ", factoresSociales=" + factoresSociales +
                ", puntosPrioridad=" + puntosPrioridad +
                ", tiempoIngreso=" + tiempoIngreso +
                '}';
    }
}
