public class TestBanco {
    public static void main(String[] args) {

        CuentaAhorro cuentaAna = new CuentaAhorro("AH001", "Ana Perez", 50000, "2024-01-15");
        CuentaCorriente cuentaLuis = new CuentaCorriente("CC001", "Luis Gomez", 20000);
        CuentaEmpresarial cuentaTech = new CuentaEmpresarial("EM001", "Tech Solutions", 200000,
                "Tech Solutions", "123456789-0");
        CuentaAhorro cuentaMaria = new CuentaAhorro("AH002", "Maria Lopez", 15000, "2024-02-01");

        System.out.println("========== INFORMACION INICIAL ==========");
        cuentaAna.mostrarInfo();
        cuentaLuis.mostrarInfo();
        cuentaTech.mostrarInfo();
        cuentaMaria.mostrarInfo();

        System.out.println("========== OPERACIONES ==========");

        System.out.println("\nAna Perez deposita $10000");
        cuentaAna.depositar(10000);

        System.out.println("\nLuis Gomez retira $25000");
        cuentaLuis.retirar(25000);

        System.out.println("\nTech Solutions retira $10000");
        cuentaTech.retirar(10000);

        System.out.println("\nMaria Lopez intenta retirar $20000");
        cuentaMaria.retirar(20000);

        System.out.println("\n========== APLICAR INTERESES ==========");
        cuentaAna.aplicarInteres();
        cuentaLuis.aplicarInteres();
        cuentaTech.aplicarInteres();
        cuentaMaria.aplicarInteres();

        System.out.println("\n========== ESTADO FINAL ==========");
        cuentaAna.mostrarInfo();
        cuentaLuis.mostrarInfo();
        cuentaTech.mostrarInfo();
        cuentaMaria.mostrarInfo();

        System.out.println("========== RESUMEN ==========");

        int totalCuentas = 4;

        double saldoTotal = cuentaAna.getSaldo()
                + cuentaLuis.getSaldo()
                + cuentaTech.getSaldo()
                + cuentaMaria.getSaldo();

        double promedioSaldo = saldoTotal / totalCuentas;

        CuentaBancaria cuentaMayor = cuentaAna;

        if (cuentaLuis.getSaldo() > cuentaMayor.getSaldo()) {
            cuentaMayor = cuentaLuis;
        }

        if (cuentaTech.getSaldo() > cuentaMayor.getSaldo()) {
            cuentaMayor = cuentaTech;
        }

        if (cuentaMaria.getSaldo() > cuentaMayor.getSaldo()) {
            cuentaMayor = cuentaMaria;
        }

        System.out.println("Total de cuentas: " + totalCuentas);
        System.out.println("Saldo total: $" + String.format("%.2f", saldoTotal));
        System.out.println("Promedio de saldo: $" + String.format("%.2f", promedioSaldo));

        System.out.println("Cuenta con mayor saldo:");
        System.out.println("Numero: " + cuentaMayor.getNumeroCuenta());
        System.out.println("Titular: " + cuentaMayor.getTitular());
        System.out.println("Saldo: $" + String.format("%.2f", cuentaMayor.getSaldo()));
    }
}
