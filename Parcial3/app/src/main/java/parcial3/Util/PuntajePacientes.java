package parcial3.Util;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import parcial3.Model.Paciente;

//Esta clase define un sistema de puntos que le asigna un puntaje a un paciente según sus condiciones, validando los criterios y sumandole su valor correspondiente
public class PuntajePacientes {

    private static final Logger logger = LogManager.getLogger(PuntajePacientes.class);
    // Estos son los puntos que manejamos para cada nivel de prioridad
    private static final int PUNTOS_ALTA = 100;
    private static final int PUNTOS_MEDIA = 50;
    private static final int PUNTOS_BAJA = 20;

    // Para no quemar los datos de criterio, entonces definimos unas litas que
    // contienen los datos
    private static final List<String> ANTECEDENTES_CRITICOS = List.of("cáncer", "insuficiencia", "epoc");
    private static final List<String> ANTECEDENTES_MEDIOS = List.of("hipertensión", "diabetes");
    private static final List<String> DOLENCIAS_CRITICAS = List.of("dolor torácico", "dificultad respiratoria",
            "trauma", "hemorragia");
    private static final List<String> DOLENCIAS_MEDIAS = List.of("fractura", "fiebre alta", "dolor abdominal",
            "vómito");
    private static final List<String> FACTORES_CRITICOS = List.of("embarazada", "menor sin acompañante", "vive solo");
    private static final List<String> FACTORES_MEDIOS = List.of("apoyo familiar");

    // Con este método sumamos los puntos para cada criterio devolviendo el total
    // para un paciente. Esto nos permite con una llamada obtener el puntaje total
    public static int calcularPuntosTotales(Paciente paciente) {
        try {
            if (paciente == null) {
                logger.warn("El paciente recibido es nulo");
                throw new IllegalArgumentException("El paciente no puede ser nulo");
            }
            int puntosTotales = 0;
            puntosTotales += calcularPuntosEdad(paciente);
            puntosTotales += calcularPuntosAntecedentes(paciente);
            puntosTotales += calcularPuntosDolencia(paciente);
            puntosTotales += calcularPuntosSignosVitales(paciente);
            puntosTotales += calcularPuntosNivelDolor(paciente);
            puntosTotales += calcularPuntosFactorSocial(paciente);
            logger.info("Puntaje total calculado para paciente ID: " + paciente.getId() + " = " + puntosTotales);
            return puntosTotales;
        } catch (IllegalArgumentException e) {
            logger.warn("Error de validación al calcular puntaje: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.warn("Excepción inesperada al calcular puntaje", e);
            throw new RuntimeException("Error inesperado al calcular puntaje", e);
        }
    }

    // Método que calculo los puntos según la edad del paciente
    private static int calcularPuntosEdad(Paciente paciente) {

        try {
            int edadPaciente = paciente.getEdad();
            if (edadPaciente < 1 || edadPaciente > 70) {
                return PUNTOS_ALTA;
            } else if (edadPaciente >= 40 && edadPaciente <= 70) {
                return PUNTOS_MEDIA;
            }
            return PUNTOS_BAJA;
        } catch (Exception e) {
            logger.warn("Error al calcular puntos por edad", e);
            throw new RuntimeException("Error al calcular puntos por edad", e);
        }
    }

    // Método que calcula los puntos según los antecedentes médicos del paciente
    private static int calcularPuntosAntecedentes(Paciente paciente) {

        try {
            int maxPuntos = PUNTOS_BAJA;
            String antecedenteLowerCase;
            for (String antecedente : paciente.getAntecedentes()) {
                antecedenteLowerCase = antecedente.toLowerCase();
                // Usamos stream para mapear los antecedentes, para buscar si nuetro antecedente
                // en antecedenteLowerCase coincida con alguno de la lista
                // esto evita tener que recorrer con otro ciclo
                if (ANTECEDENTES_CRITICOS.stream().anyMatch(antecedenteLowerCase::contains)) {
                    return PUNTOS_ALTA;
                } else if (ANTECEDENTES_MEDIOS.stream().anyMatch(antecedenteLowerCase::contains)) {
                    maxPuntos = PUNTOS_MEDIA;
                }
            }
            return maxPuntos;
        } catch (Exception e) {
            logger.warn("Error al calcular puntos por antecedentes", e);
            throw new RuntimeException("Error al calcular puntos por antecedentes", e);
        }
    }

    // Método que calcula los puntos según las dolencias del paciente
    private static int calcularPuntosDolencia(Paciente paciente) {

        try {
            int maxPuntos = PUNTOS_BAJA;
            String dolenciaLowerCase;
            for (String dolencia : paciente.getDolencias()) {
                dolenciaLowerCase = dolencia.toLowerCase();
                // Usamos stream para mapear las dolencias, para buscar si nuetro dolencia en
                // dolenciaLowerCase coincida con alguno de la lista
                // esto evita tener que recorrer con otro ciclo
                if (DOLENCIAS_CRITICAS.stream().anyMatch(dolenciaLowerCase::contains)) {
                    return PUNTOS_ALTA;
                } else if (DOLENCIAS_MEDIAS.stream().anyMatch(dolenciaLowerCase::contains)) {
                    maxPuntos = PUNTOS_MEDIA;
                }
            }
            return maxPuntos;
        } catch (Exception e) {
            logger.warn("Error al calcular puntos por dolencias", e);
            throw new RuntimeException("Error al calcular puntos por dolencias", e);
        }
    }

    // Método que calcula los puntos según los signos vitales del paciente
    private static int calcularPuntosSignosVitales(Paciente paciente) {

        try {
            if (paciente.getSignosVitales().getSaturacionOxigeno() < 90 ||
                    paciente.getSignosVitales().getTemperatura() > 40) {
                return PUNTOS_ALTA;
            } else if (paciente.getSignosVitales().getSaturacionOxigeno() >= 90 &&
                    paciente.getSignosVitales().getSaturacionOxigeno() <= 94 ||
                    paciente.getSignosVitales().getTemperatura() >= 38 &&
                            paciente.getSignosVitales().getTemperatura() <= 39.9) {
                return PUNTOS_MEDIA;
            }
            return PUNTOS_BAJA;
        } catch (Exception e) {
            logger.warn("Error al calcular puntos por signos vitales", e);
            throw new RuntimeException("Error al calcular puntos por signos vitales", e);
        }
    }

    // Método que calcula los puntos según el nivel de dolor del paciente
    private static int calcularPuntosNivelDolor(Paciente paciente) {

        try {
            int dolor = paciente.getNivelDolor();
            if (dolor >= 8 && dolor <= 10) {
                return PUNTOS_ALTA;
            } else if (dolor >= 5 && dolor <= 7) {
                return PUNTOS_MEDIA;
            }
            return PUNTOS_BAJA;
        } catch (Exception e) {
            logger.warn("Error al calcular puntos por nivel de dolor", e);
            throw new RuntimeException("Error al calcular puntos por nivel de dolor", e);
        }
    }

    // Método que calcula los puntos según los factores sociales del paciente
    private static int calcularPuntosFactorSocial(Paciente paciente) {

        try {
            int maxPuntos = PUNTOS_BAJA; // Iniciamos desde baja prioridad
            String factorLowerCase;
            for (String factor : paciente.getFactoresSociales()) {
                factorLowerCase = factor.toLowerCase();
                // Estos son casos particulares: "menor sin acompañante" y "vive solo" con edad
                // > 70.
                // Se pueden quemar para este caso,
                // ya que son condiciones que juntas definen alta prioridad. De momento no
                // duplicamos o añadimos más datos "redundantes"
                // a las listas
                if (FACTORES_CRITICOS.stream().anyMatch(factorLowerCase::contains)
                        || (factorLowerCase.contains("menor") && factorLowerCase.contains("sin acompañante"))
                        || (factorLowerCase.contains("vive solo") && paciente.getEdad() > 70)) {
                    return PUNTOS_ALTA;
                } else if (FACTORES_MEDIOS.stream().anyMatch(factorLowerCase::contains)) {
                    maxPuntos = PUNTOS_MEDIA;
                }
            }
            return maxPuntos;
        } catch (Exception e) {
            logger.warn("Error al calcular puntos por factores sociales", e);
            throw new RuntimeException("Error al calcular puntos por factores sociales", e);
        }
    }
}
