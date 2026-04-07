import java.util.*;
void main() {

    Scanner teclado = new Scanner(System.in);
    List<Paciente> lista = new ArrayList<>();

    int opcion;

    do {
        System.out.println("MENU");
        System.out.println("1 Registrar particular");
        System.out.println("2 Registrar EPS");
        System.out.println("3 Registrar VIP");
        System.out.println("4 Buscar paciente por documento");
        System.out.println("5 Mostrar todos");
        System.out.println("6 Mostrar pacientes por tipo");
        System.out.println("7 Calcular costo de consulta ");
        System.out.println("8 Mostrar consultas costosas");
        System.out.println("9 Mostrar paciente que mas pago");
        System.out.println("10 Salir");

        opcion = teclado.nextInt();

        switch (opcion) {

            case 1 -> {
                System.out.println("  Paciente Particular  ");
                System.out.print("Nombre: ");
                String nombre = teclado.next();
                System.out.print("Documento: ");
                String doc = teclado.next();
                System.out.print("Costo: ");
                double costo = teclado.nextDouble();

                lista.add(new PacientePa(nombre, doc, costo));
            }

            case 2 -> {
                System.out.print("Nombre: ");
                String nombre = teclado.next();
                System.out.print("Documento: ");
                String doc = teclado.next();
                System.out.print("Costo: ");
                double costo = teclado.nextDouble();
                System.out.print("EPS: ");
                String eps = teclado.next();

                lista.add(new PacienteEPS(nombre, doc, costo, eps));
            }

            case 3 -> {
                System.out.print("Nombre: ");
                String nombre = teclado.next();
                System.out.print("Documento: ");
                String doc = teclado.next();
                System.out.print("Costo: ");
                double costo = teclado.nextDouble();
                System.out.print("Años fidelidad: ");
                int anios = teclado.nextInt();

                lista.add(new PacienteVip(nombre, doc, costo, anios));
            }

            case 4 -> {
                System.out.println("Ingrese el numero de identificacion del paciente");
                String doc = teclado.next();

                Paciente encontrado = null;

                for (Paciente p : lista) {
                    if (p.getDocumento().equals(doc)) {
                        encontrado = p;
                    }
                }

                if (encontrado != null) {
                    encontrado.mostrarDatos(encontrado.calcularCostoFinal());
                } else {
                    System.out.println("Paciente no encontrado");
                }
            }
            case 5 -> { // MOSTRAR TODOS
                    for (Paciente p : lista) {
                        p.mostrarDatos(p.calcularCostoFinal());
                        System.out.println("");
                    }

                }


            case 6 -> { // POR TIPO
                int op;
                do {
                    System.out.println("1 Particular");
                    System.out.println("2 EPS");
                    System.out.println("3 VIP");
                    System.out.println("4 Salir");

                    op = teclado.nextInt();

                    switch (op) {

                        case 1 -> {
                            for (Paciente p : lista) {
                                if (p instanceof PacientePa) {
                                    p.mostrarDatos(p.calcularCostoFinal());
                                }
                            }
                        }

                        case 2 -> {
                            for (Paciente p : lista) {
                                if (p instanceof PacienteEPS) {
                                    p.mostrarDatos(p.calcularCostoFinal());
                                }
                            }
                        }

                        case 3 -> {
                            for (Paciente p : lista) {
                                if (p instanceof PacienteVip) {
                                    p.mostrarDatos(p.calcularCostoFinal());
                                }
                            }
                        }

                        default -> System.out.println("Opcion invalida");
                    }

                } while (op != 4);
            }

            case 7 -> {
                System.out.print("Documento: ");
                String doc = teclado.next();

                for (Paciente p : lista) {
                    if (p.getDocumento().equalsIgnoreCase(doc)) {
                        System.out.println("Costo final: " + p.calcularCostoFinal());
                    }
                }
            }

            case 8 -> {
                for (Paciente p : lista) {
                    if (p.esConsultaCostosa()) {
                        p.mostrarDatos(p.calcularCostoFinal());
                    }
                }
            }

            case 9 -> {
                if (lista.isEmpty()) {
                    System.out.println("No hay pacientes");
                } else {

                    Paciente mayor = lista.get(0);

                    for (Paciente p : lista) {
                        if (p.calcularCostoFinal() > mayor.calcularCostoFinal()) {
                            mayor = p;
                        }
                    }

                    System.out.println("Paciente que mas pago:");
                    mayor.mostrarDatos(mayor.calcularCostoFinal());
                }
            }

            default -> System.out.println("Opcion invalida");
        }

    } while (opcion != 10);
}


