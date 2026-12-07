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

    public abstract boolean sacar(double valor);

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
