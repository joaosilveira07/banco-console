public class ContaCorrente extends Conta{


    public ContaCorrente(int numConta, Cliente titular){
        super(numConta, titular);
    }

    @Override
    protected double tarifa(){
        return 1;
    }

    @Override
    protected double limite(){
        return 500;
    }



}
