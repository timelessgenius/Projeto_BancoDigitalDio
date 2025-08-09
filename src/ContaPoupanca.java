public class ContaPoupanca extends Conta{

    public ContaPoupanca(int agencia, int numero, double saldo, Cliente cliente) {
        super(agencia, numero, saldo, cliente);
    }

    @Override
    public String imprimirExtrato(){
        return super.imprimirExtrato() + "\nTipo da conta: " + "Conta Poupança";
    }

    

   

   
    
    
}
