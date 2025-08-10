public class App {
    public static void main(String[] args) throws Exception {
        Banco b = new Banco("Caixa Econômica Federal");

        b.adicionarConta(new ContaCorrente(12, 100, 1000, new Cliente("Matheus")));
        b.adicionarConta(new ContaPoupanca(1432, 12, 125, new Cliente("Pedro Henrique")));
        b.adicionarConta(new ContaCorrente(155, 1122, 245, new Cliente("Fábio")));

        System.out.println();


        b.imprimirDados();

        b.removerConta(133);
        
        System.out.println();

        // b.removerConta(100);

        System.out.println();

        b.imprimirDados();

       // b.adicionarConta(new ContaCorrente(120, 1110, 5000, null));
        
       b.realizarTransferencia(100, new ContaPoupanca(1432, 12, 125, new Cliente("Pedro Henrique")), new ContaCorrente(12, 100, 1000, new Cliente("Matheus")));
       
       System.out.println();
       
       b.imprimirDados();

    }
}
