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

}
