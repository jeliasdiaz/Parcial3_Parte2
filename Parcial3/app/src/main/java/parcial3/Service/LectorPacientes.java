package parcial3.Service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import parcial3.Model.Paciente;
import parcial3.Model.SignosVitales;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

// Clase auxiliar para mapear pacientes desde JSON
class PacienteJSON {
    String id;
    int edad;
    List<String> antecedentes;
    List<String> dolencias;
    SignosVitalesJSON signosVitales;
    int nivelDolor;
    List<String> factoresSociales;
}

// Clase auxiliar para mapear los signos vitales desde JSON
class SignosVitalesJSON {
    int frecuenciaCardiaca;
    String presionArterial;
    double saturacionOxigeno;
    double temperatura;
}

// Clase que usan gson para deserializar pacientes desde JSON
public class LectorPacientes {

    private static final Logger logger = LogManager.getLogger(LectorPacientes.class);
    private static final String RUTA_JSON = "C:\\Users\\david\\Documents\\GitHub\\Parcial3_Parte2\\Parcial3\\app\\src\\main\\resources\\pacientes.json";
    private static List<Paciente> pacientesLeidos = new ArrayList<>();
    private static boolean archivoLeido = false;
    private final Gson gson;

    public LectorPacientes() {
        this.gson = new Gson();
    }

    public void cargarPacientesDesdeJSON() {
        if (archivoLeido)
            return;
        try (FileReader fileReader = new FileReader(RUTA_JSON)) {
            logger.info("Leyendo el archivo de pacientes: {}", RUTA_JSON);
            Type listType = new TypeToken<List<PacienteJSON>>() {
            }.getType();
            List<PacienteJSON> pacientesJSON = gson.fromJson(fileReader, listType);
            if (pacientesJSON == null) {
                logger.warn("El archivo JSON no contiene pacientes o está mal formado");
                throw new IllegalArgumentException("El archivo JSON no contiene pacientes o está mal formado");
            }
            Paciente paciente;
            SignosVitales signosVitales;
            for (PacienteJSON pacienteJSON : pacientesJSON) {
                if (pacienteJSON == null || pacienteJSON.signosVitales == null) {
                    logger.warn("Paciente o signos vitales nulos en el JSON, se omite entrada");
                    continue;
                }
                try {
                    signosVitales = new SignosVitales(
                            pacienteJSON.signosVitales.frecuenciaCardiaca,
                            pacienteJSON.signosVitales.presionArterial,
                            pacienteJSON.signosVitales.saturacionOxigeno,
                            pacienteJSON.signosVitales.temperatura);
                    paciente = new Paciente(
                            pacienteJSON.id,
                            pacienteJSON.edad,
                            pacienteJSON.antecedentes,
                            pacienteJSON.dolencias,
                            signosVitales,
                            pacienteJSON.nivelDolor,
                            pacienteJSON.factoresSociales);
                    pacientesLeidos.add(paciente);
                } catch (IllegalArgumentException e) {
                    logger.warn("Error de validación al crear paciente desde JSON: " + e.getMessage());
                } catch (Exception e) {
                    logger.warn("Excepción inesperada al crear paciente desde JSON", e);
                }
            }
            archivoLeido = true;
            logger.info("Archivo de pacientes leído exitosamente.");
        } catch (IllegalArgumentException e) {
            logger.warn("Error de validación al leer pacientes: " + e.getMessage());
            throw e;
        } catch (IOException e) {
            logger.warn("Error de IO al leer el archivo: {}", e.getMessage());
            throw new RuntimeException("Error al leer el archivo de pacientes: " + e.getMessage());
        } catch (Exception e) {
            logger.warn("Excepción inesperada al leer pacientes desde JSON", e);
            throw new RuntimeException("Error inesperado al leer pacientes desde JSON", e);
        }
    }

    public List<Paciente> getPacientesLeidos() {
        return pacientesLeidos;
    }
}