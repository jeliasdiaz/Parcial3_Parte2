package parcial3.Model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// Esta clase nos permite definir un objeto que contiene los signos vitales de un paciente. Preferimos esta alternativa respecto a enums, pues estos útlimos
// son estáticos y no permiten la flexibilidad necesaria
public class SignosVitales {
    private static final Logger logger = LogManager.getLogger(SignosVitales.class);

    private int frecuenciaCardiaca;
    private String presionArterial;
    private double saturacionOxigeno;
    private double temperatura;

    public SignosVitales(int frecuenciaCardiaca, String presionArterial, double saturacionOxigeno, double temperatura) {
        logger.info("Creando signos vitales: FC=" + frecuenciaCardiaca + ", PA=" + presionArterial +
                ", SO=" + saturacionOxigeno + ", T=" + temperatura);
        try {
            // Validaciones para integridad de los datos (se consulataron cuales son los valores rango reales)
            if (frecuenciaCardiaca <= 0) {
                logger.warn("Frecuencia cardiaca inválida: " + frecuenciaCardiaca);
                throw new IllegalArgumentException("La frecuencia cardiaca debe ser mayor que 0");
            }
            if (presionArterial == null || presionArterial.isEmpty()) {
                logger.warn("Presión arterial vacía o nula");
                throw new IllegalArgumentException("La presión arterial no puede ser nula o vacía");
            }
            if (saturacionOxigeno < 0 || saturacionOxigeno > 100) {
                logger.warn("Saturación de oxígeno fuera de rango: " + saturacionOxigeno);
                throw new IllegalArgumentException("La saturación de oxígeno debe estar entre 0 y 100");
            }
            if (temperatura < 27 || temperatura > 45) {
                logger.warn("Temperatura fuera de rango: " + temperatura);
                throw new IllegalArgumentException("La temperatura debe estar entre 27 y 45 grados celsius");
            }
            this.frecuenciaCardiaca = frecuenciaCardiaca;
            this.presionArterial = presionArterial;
            this.saturacionOxigeno = saturacionOxigeno;
            this.temperatura = temperatura;
            logger.info("Signos vitales creados exitosamente.");

        } catch (IllegalArgumentException e) {
            logger.warn("Error al crear signos vitales: " + e.getMessage());
            throw e;
        //Para cubrir excepciones genericas
        } catch (Exception e) {
            logger.warn("Excepción generica al crear signos vitales", e);
            throw new RuntimeException("Error generico al crear signos vitales", e);
        }
    }

    public int getFrecuenciaCardiaca() {
        return frecuenciaCardiaca;
    }

    public String getPresionArterial() {
        return presionArterial;
    }

    public double getSaturacionOxigeno() {
        return saturacionOxigeno;
    }

    public double getTemperatura() {
        return temperatura;
    }
}