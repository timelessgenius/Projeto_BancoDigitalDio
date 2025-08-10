import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarConta(Conta c) {
        if (c.getCliente() == null) {
            System.out.println("Conta inválida!");
        } else {
            contas.add(c);
            System.out.println("Conta adicionada com sucesso!");
        }
    }

    public void removerConta(int numeroConta) {
        boolean removido = false;
        if (numeroConta <= 0) {
            System.out.println("Número de conta inválido");
        } else {
            for (Conta c : contas) {
                if (c.getNumero() == numeroConta) {
                    contas.remove(c);
                    removido = true;
                    break;
                }
            }
            if (removido == false) {
                System.out.println("A conta com o número: " + numeroConta + " não existe!");
            } else {
                System.out.println("Conta removida com sucesso!");
            }
        }

    }

    public void imprimirDados() {
        System.out.println("Banco: " + this.getNome());
        System.out.println();

        for (Conta c : contas)
            System.out.println(c.imprimirExtrato() + "\n");
    }

    public void realizarTransferencia(double valor, Conta contaDestino, Conta contaOrigem) {
        boolean transferido = false;
        if(contaDestino.equals(contaOrigem)){
            System.out.println("Não é possível realizar uma transferência entre a mesma conta!");
            return;
        } 
            
        if (contas.contains(contaDestino) && contas.contains(contaOrigem) && valor > 0) {
            for (Conta c_aux : contas) {
                if (c_aux.equals(contaOrigem)) {
                    c_aux.sacar(valor);
                    for (Conta c : contas) {
                        if (c.equals(contaDestino)) {
                            c.depositar(valor);
                            transferido = true;
                            break;
                        }
                    }
                }
                break;
            }
            if (transferido)
                System.out.println("Valor: R$" + valor + " foi transferido com sucesso!");
            else
                System.out.println("Não foi possível realizar essa operação!");
        }
    }

}
