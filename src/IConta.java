public interface IConta {
    void sacar(double valor);
    void depositar(double valor);
    String imprimirExtrato();

    // Removi o método de transferência original para criar um novo envolvendo todas as contas do sistema, assim facilitando a transferência monetária entre as contas que estão presentes na List<Conta>.
}
