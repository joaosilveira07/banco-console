public class ContaPoupanca extends Conta{

    public ContaPoupanca (int numConta, Cliente titular){
        super(numConta, titular);
    }

    @Override
    protected double tarifa(){
        return 0;
    }

    @Override
    protected double limite(){
        return 0;
    }



    public void renderMes(){

    }
}
