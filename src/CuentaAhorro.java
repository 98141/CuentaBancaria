public class CuentaAhorro extends CuentaBancaria{
    private String fechaApertura;

    public CuentaAhorro(String numeroCuenta, String titular, double saldoInicial, String fechaApertura) {
        super(numeroCuenta, titular, validarSaldoMinimo(saldoInicial), 2.5);
        this.fechaApertura = fechaApertura;
    }

    private static double validarSaldoMinimo(double saldoInicial) {
        if (saldoInicial < 10000) {
            throw new IllegalArgumentException("La cuenta de ahorro requiere minimo $10000 para abrirse.");
        }
        return saldoInicial;
    }

    public String getFechaApertura() {
        return fechaApertura;
    }

    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: el monto a retirar debe ser positivo.");
            return;
        }

        if (monto > getSaldo()) {
            System.out.println("Error: saldo insuficiente en cuenta de ahorro.");
            return;
        }

        setSaldo(getSaldo() - monto);
        System.out.println("Retiro exitoso: $" + String.format("%.2f", monto));
        System.out.println("Nuevo saldo: $" + String.format("%.2f", getSaldo()));
    }

    @Override
    public void mostrarInfo() {
        System.out.println("===== CUENTA DE AHORRO =====");
        super.mostrarInfo();
        System.out.println("Fecha de apertura: " + fechaApertura);
        System.out.println();
    }
}
