public class Paciente {
    protected String nombre;
    protected String documento;
    protected double costoConsulta;

    public Paciente() {}

    public Paciente(String nombre, String documento, double costoConsulta) {
        this.nombre = nombre;
        this.documento = documento;
        this.costoConsulta = costoConsulta;
    }

    public String getDocumento() {
        return documento;
    }

    public double getCostoConsulta() {
        return costoConsulta;
    }

    // METODOS

    public double calcularCostoFinal() {
        return costoConsulta;
    }

    public double aplicarDescuento(double porcentaje) {
        double desc = costoConsulta * porcentaje;
        return costoConsulta - desc;
    }

    public double aplicarRecargo(double porcentaje) {
        double rec = costoConsulta * porcentaje;
        return costoConsulta + rec;
    }

    public boolean esConsultaCostosa() {
        return costoConsulta > 300000;
    }

    public void mostrarDatos(double costoFinal) {
        System.out.println("Nombre: " + nombre);
        System.out.println("Documento: " + documento);
        System.out.println("Costo base: " + costoConsulta);
        System.out.println("Costo final: " + costoFinal);
    }
}