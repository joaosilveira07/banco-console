public abstract class Conta {
    private int numConta;
    private double saldo;
    private Cliente titular;

    public Conta(int numConta, Cliente titular){
        this.numConta = numConta;
        this.saldo = 0;
        this.titular = titular;
    }

    public boolean depositar(double valor){
        if (valor <= 0){
            return false;
        }
        this.saldo += valor;
        return true;
    }

    protected boolean debitar(double valor){
        if (valor > 0){
            this.saldo -= valor;
            return true;
        }
        return false;
    }

    public boolean sacar(double valor){
        if (valor <= 0){
            return false;
        }

        double custo = valor + tarifa();
        double saldoDepois = this.saldo - custo;
        if (saldoDepois < -limite()){
            return false;
        }

        this.saldo = saldoDepois;
        return true;
    }

    protected abstract double tarifa();

    protected abstract double limite();

    public int getNumConta() {
        return numConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getTitular() {
        return titular;
    }
}
