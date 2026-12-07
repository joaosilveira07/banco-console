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
            System.out.println("Não foi possível realizar este depósito.");
            return false;
        }
        this.saldo += valor;
        return true;
    }

    protected void debitar(double valor){
        if (valor > 0){
            this.saldo -= valor;
        }
        System.out.println("Não foi possível debitar esse valor da conta.");
    }

    public abstract boolean sacar(double valor);

    public abstract boolean transferencia(double valor, Cliente c1, Cliente c2);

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
