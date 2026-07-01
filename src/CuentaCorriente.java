public class CuentaCorriente extends CuentaBancaria{
    private double limiteSobregiro;
    private double porcentajeComisionSobregiro;

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial,
                           double limiteSobregiro, double porcentajeComisionSobregiro) {
        super(numeroCuenta, titular, saldoInicial, 0.0);
        this.limiteSobregiro = limiteSobregiro;
        this.porcentajeComisionSobregiro = porcentajeComisionSobregiro;
    }

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial) {
        this(numeroCuenta, titular, saldoInicial, 50000, 5.0);
    }

    public double getLimiteSobregiro() {
        return limiteSobregiro;
    }

    public double getPorcentajeComisionSobregiro() {
        return porcentajeComisionSobregiro;
    }

    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: el monto a retirar debe ser positivo.");
            return;
        }

        if (monto > getSaldo() + limiteSobregiro) {
            System.out.println("Error: supera el limite de sobregiro.");
            return;
        }

        setSaldo(getSaldo() - monto);

        System.out.println("Retiro exitoso: $" + String.format("%.2f", monto));

        if (getSaldo() < 0) {
            double montoSobregirado = Math.abs(getSaldo());
            double comision = montoSobregirado * (porcentajeComisionSobregiro / 100);

            setSaldo(getSaldo() - comision);

            System.out.println("Comision por sobregiro: $" + String.format("%.2f", comision));
        }

        System.out.println("Nuevo saldo: $" + String.format("%.2f", getSaldo()));
    }

    @Override
    public void mostrarInfo() {
        System.out.println("===== CUENTA CORRIENTE =====");
        super.mostrarInfo();
        System.out.println("Limite de sobregiro: $" + String.format("%.2f", limiteSobregiro));
        System.out.println("Comision por sobregiro: " + porcentajeComisionSobregiro + "%");
        System.out.println();
    }
}
