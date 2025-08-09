public class ContaCorrente extends Conta {

    public ContaCorrente(int agencia, int numero, double saldo, Cliente cliente) {
        super(agencia, numero, saldo, cliente);
    }

    @Override
    public String imprimirExtrato(){
        return super.imprimirExtrato() + "\nTipo da conta: " + "Conta Corrente";
    }

  
   
}
