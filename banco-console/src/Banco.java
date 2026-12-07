import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Conta> contas = new ArrayList<>();
    private int proximoNumero = 1;

    private Cliente buscarCliente(String cpf){
        for (Cliente c : clientes){
            if (c.getCpf().equals(cpf)){
                return c;
            }
        }
        return null;
    }

    private Conta buscarConta(int numConta){
        for (Conta c : contas){
            if (c.getNumConta() == numConta){
                return c;
            }
        }
        return null;
    }


}
