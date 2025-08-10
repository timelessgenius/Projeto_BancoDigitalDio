import java.util.Objects;

public abstract class Conta implements IConta{
    
    private int agencia;
    private int numero;
    private double saldo;
    private Cliente cliente;

    public Conta(int agencia, int numero, double saldo, Cliente cliente) {
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldo;
        this.cliente = cliente;
    }

    public int getAgencia() {
        return agencia;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.numero);
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;

        Conta c = (Conta) o;

        return Objects.equals(this.numero, c.numero);
    }
    
    @Override
    public void sacar(double valor) {
        if (valor > 0) {
            if (this.saldo > valor) {
                this.setSaldo(this.getSaldo() - valor);
                System.out.println(
                        "Foi sacado da sua conta: R$" + valor + " e seu novo saldo é de: R$" + this.getSaldo());
            } else {
                System.out.println("Você não possui saldo suficiente para realizar esse saque!");
            }
        } else {
            System.out.println("Valor inválido, insira um valor válido para concluir a operação desejada!");
        }
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            this.setSaldo(this.getSaldo() + valor);
            System.out.println(
                    "Foi depositado na sua conta: R$" + valor + " e seu novo saldo é de: R$" + this.getSaldo());
        } else {
            System.out.println("Valor inválido, insira um valor válido para concluir a operação desejada!");
        }
    }

    @Override
    public String imprimirExtrato(){
        return "Conta: " + "\nTitular: " + this.cliente.getNome() + "\nAgência: " + this.getAgencia() + "\nNúmero: " + this.getNumero() + "\nSaldo: R$" + this.getSaldo();
    }



}
