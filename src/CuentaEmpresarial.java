public class CuentaEmpresarial extends CuentaBancaria {

    private String nombreEmpresa;
    private String rut;
    private double comisionRetiro;

    public CuentaEmpresarial(String numeroCuenta, String titular, double saldoInicial,
                             String nombreEmpresa, String rut) {
        super(numeroCuenta, titular, validarSaldoMinimo(saldoInicial), 1.5);
        this.nombreEmpresa = nombreEmpresa;
        this.rut = rut;
        this.comisionRetiro = 2000;
    }

    private static double validarSaldoMinimo(double saldoInicial) {
        if (saldoInicial < 100000) {
            throw new IllegalArgumentException("La cuenta empresarial requiere minimo $100000 para abrirse.");
        }
        return saldoInicial;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public String getRut() {
        return rut;
    }

    public double getComisionRetiro() {
        return comisionRetiro;
    }

    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: el monto a retirar debe ser positivo.");
            return;
        }

        if (monto + comisionRetiro > getSaldo()) {
            System.out.println("Error: saldo insuficiente para retirar y pagar la comision.");
            return;
        }

        setSaldo(getSaldo() - monto);
        setSaldo(getSaldo() - comisionRetiro);

        System.out.println("Retiro exitoso: $" + String.format("%.2f", monto));
        System.out.println("Comision por retiro: $" + String.format("%.2f", comisionRetiro));
        System.out.println("Nuevo saldo: $" + String.format("%.2f", getSaldo()));
    }

    @Override
    public void mostrarInfo() {
        System.out.println("===== CUENTA EMPRESARIAL =====");
        super.mostrarInfo();
        System.out.println("Nombre empresa: " + nombreEmpresa);
        System.out.println("RUT: " + rut);
        System.out.println("Comision por retiro: $" + String.format("%.2f", comisionRetiro));
        System.out.println();
    }
}
