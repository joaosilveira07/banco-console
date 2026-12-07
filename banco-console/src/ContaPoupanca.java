public class ContaPoupanca extends Conta{

    public ContaPoupanca (int numConta, Cliente titular){
        super(numConta, titular);
    }

    @Override
    public boolean sacar(double valor) {
        if (getSaldo() > valor){
            debitar(valor);
            return true;
        }
        return false;
    }

    public void renderMes(){

    }
}
