public class PacientePa extends Paciente {

    public PacientePa() {}

    public PacientePa(String nombre, String documento, double costoConsulta) {
        super(nombre, documento, costoConsulta);
    }


    public double calcularCostoFinal() {
        double total;

        if (costoConsulta >= 400000) {
            total = aplicarDescuento(0.15);
        } else if (costoConsulta >= 200000) {
            total = aplicarDescuento(0.10);
        } else if (costoConsulta <= 50000) {
            total = aplicarRecargo(0.05);
        } else {
            total = costoConsulta;
        }

        return total;
    }
}