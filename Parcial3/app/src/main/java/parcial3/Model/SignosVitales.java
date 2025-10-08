package parcial3.Model;

// Esta clase nos permite definir un objeto que contiene los signos vitales de un paciente. Preferimos esta alternativa respecto a enums, pues estos útlimos
// son estáticos y no permiten la flexibilidad necesaria
public class SignosVitales {

    private int frecuenciaCardiaca;
    private String presionArterial;
    private double saturacionOxigeno;
    private double temperatura;

    public SignosVitales(int frecuenciaCardiaca, String presionArterial, double saturacionOxigeno, double temperatura) {
        this.frecuenciaCardiaca = frecuenciaCardiaca;
        this.presionArterial = presionArterial;
        this.saturacionOxigeno = saturacionOxigeno;
        this.temperatura = temperatura;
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