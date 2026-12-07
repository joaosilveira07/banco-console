public class ContaCorrente extends Conta{


    public ContaCorrente(int numConta, Cliente titular){
        super(numConta, titular);
    }

    @Override
    public boolean sacar(double valor) {
        double valorComTarifa = valor + 1;
        if (getSaldo() >= valorComTarifa){
            debitar(valorComTarifa);
            return true;
        }
        return false;
    }

    @Override
    public boolean transferencia(double valor, Cliente c1, Cliente c2) {
        if (valor > getSaldo()){
            return false;
        }

    }
}
