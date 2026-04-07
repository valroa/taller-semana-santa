public class PacienteEPS extends Paciente {
    private String nombreEPS;

    public PacienteEPS() {}

    public PacienteEPS(String nombre, String documento, double costoConsulta, String nombreEPS) {
        super(nombre, documento, costoConsulta);
        this.nombreEPS = nombreEPS;
    }


    public double calcularCostoFinal() {
        double porcentaje;
        double copago;

        if (costoConsulta >= 300000) {
            porcentaje = 0.25;
        } else if (costoConsulta >= 80000) {
            porcentaje = 0.20;
        } else {
            porcentaje = 0.30;
        }

        copago = costoConsulta * porcentaje;

        if (esConsultaCostosa()) {
            copago = copago - (copago * 0.05);
        }

        return copago;
    }
}