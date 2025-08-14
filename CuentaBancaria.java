public class CuentaBancaria {
    String nombreCliente;
    String numeroCuentaBancaria;
    double saldoDisponible;

    public CuentaBancaria(String nombreCliente, String numeroCuentaBancaria, double saldoInicial) {
        this.nombreCliente = nombreCliente;
        this.numeroCuentaBancaria = numeroCuentaBancaria;
        this.saldoDisponible = saldoInicial;
    }

    public void mostrarInformacion() {
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Número de cuenta: " + numeroCuentaBancaria);
        System.out.println("Saldo disponible: $" + saldoDisponible);
    }

    public void ingresarDinero(double cantidad) {
        if (cantidad > 0) {
            saldoDisponible += cantidad;
            System.out.println(nombreCliente + " ingresó $" + cantidad + ". Saldo actual: $" + saldoDisponible);
        } else {
            System.out.println("La cantidad a ingresar debe ser mayor que 0.");
        }
    }

    public void sacarDinero(double cantidad) {
        if (cantidad > 0 && cantidad <= saldoDisponible) {
            saldoDisponible -= cantidad;
            System.out.println(nombreCliente + " retiró $" + cantidad + ". Saldo actual: $" + saldoDisponible);
        } else if (cantidad > saldoDisponible) {
            System.out.println("Fondos insuficientes para retirar $" + cantidad);
        } else {
            System.out.println("La cantidad a retirar debe ser mayor que 0.");
        }
    }

    public void enviarDinero(CuentaBancaria cuentaDestino, double cantidad) {
        if (cantidad > 0 && cantidad <= saldoDisponible) {
            saldoDisponible -= cantidad;
            cuentaDestino.saldoDisponible += cantidad;
            System.out.println(nombreCliente + " envió $" + cantidad + " a " + cuentaDestino.nombreCliente);
            System.out.println("Saldo de " + nombreCliente + ": $" + saldoDisponible);
            System.out.println("Saldo de " + cuentaDestino.nombreCliente + ": $" + cuentaDestino.saldoDisponible);
        } else if (cantidad > saldoDisponible) {
            System.out.println("Fondos insuficientes para enviar $" + cantidad);
        } else {
            System.out.println("La cantidad a enviar debe ser mayor que 0.");
        }
    }

    public static void main(String[] args) {
        CuentaBancaria cliente1 = new CuentaBancaria("Luis Ramírez", "555888999", 1200);
        CuentaBancaria cliente2 = new CuentaBancaria("Ana Torres", "111222333", 650);

        System.out.println("=== Información inicial ===");
        cliente1.mostrarInformacion();
        System.out.println();
        cliente2.mostrarInformacion();
        System.out.println();

        cliente1.ingresarDinero(400);
        cliente1.sacarDinero(250);
        cliente1.enviarDinero(cliente2, 500);
        System.out.println();

        System.out.println("=== Información final ===");
        cliente1.mostrarInformacion();
        System.out.println();
        cliente2.mostrarInformacion();
    }
}
