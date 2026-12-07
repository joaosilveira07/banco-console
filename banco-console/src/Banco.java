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

    public String cadastrarCliente (String nome, String cpf){
        if (buscarCliente(cpf) != null){
            return "Já existe cliente com este CPF " + cpf + ".";
        }
        clientes.add(new Cliente(nome, cpf));
        return "Cliente " + nome + " cadastrado.";
    }

    public String criarConta(String cpf, int tipo){
        Cliente titular = buscarCliente(cpf);
        if (titular == null){
            return "Cliente não encontrado";
        }

        Conta nova;
        if (tipo == 1){
            nova = new ContaCorrente(proximoNumero, titular);
        } else if (tipo == 2){
            nova = new ContaPoupanca(proximoNumero, titular);
        } else {
            return "Tipo inválido";
        }

        contas.add(nova);
        proximoNumero++;
        return "Conta "+ nova.getNumConta() + " aberta para " + titular.getNome() + ".";
    }

    // to do peça 4
}
