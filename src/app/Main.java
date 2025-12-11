import java.util.Scanner;

public class Main {
    private static ContaRepository contaRepository = new ContaRepository();
    private static TransacaoService transacaoService = new TransacaoService();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        boolean continuar = true;
        
        while (continuar) {
            exibirMenu();
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar buffer
            
            switch (opcao) {
                case 1 -> criarConta();
                case 2 -> realizarDeposito();
                case 3 -> realizarSaque();
                case 4 -> realizarTransferencia();
                case 5 -> realizarPix();
                case 6 -> consultarSaldo();
                case 7 -> exibirExtrato();
                case 8 -> {
                    System.out.println("Encerrando sistema...");
                    continuar = false;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
        
        scanner.close();
    }
    
    private static void exibirMenu() {
        System.out.println("\n========================================");
        System.out.println("      SISTEMA BANCÁRIO - MENU");
        System.out.println("========================================");
        System.out.println("1. Criar Conta");
        System.out.println("2. Realizar Depósito");
        System.out.println("3. Realizar Saque");
        System.out.println("4. Transferir entre Contas");
        System.out.println("5. PIX");
        System.out.println("6. Consultar Saldo");
        System.out.println("7. Exibir Extrato");
        System.out.println("8. Sair");
        System.out.println("========================================");
        System.out.print("Escolha uma opção: ");
    }
    
    private static void criarConta() {
        System.out.println("\n=== CRIAR CONTA ===");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        Cliente cliente = new Cliente(cpf, nome, email, "");
        
        System.out.println("Tipo de conta: 1-Corrente | 2-Poupança");
        int tipo = scanner.nextInt();
        scanner.nextLine();
        
        String numeroConta = gerarNumeroConta();
        Conta conta;
        
        if (tipo == 1) {
            System.out.print("Limite: R$ ");
            double limite = scanner.nextDouble();
            conta = new ContaCorrente(numeroConta, cliente, limite);
        } else {
            conta = new ContaPoupanca(numeroConta, cliente);
        }
        
        contaRepository.salvar(conta);
        System.out.println("Conta criada com sucesso! Número: " + numeroConta);
    }
    
    private static void realizarDeposito() {
        System.out.print("Número da conta: ");
        String numero = scanner.nextLine();
        Conta conta = contaRepository.buscarPorNumero(numero);
        
        if (conta == null) {
            System.out.println("Conta não encontrada!");
            return;
        }
        
        System.out.print("Valor do depósito: R$ ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        
        conta.depositar(valor);
        System.out.println("Depósito realizado com sucesso!");
    }
    
    private static void realizarSaque() {
        System.out.print("Número da conta: ");
        String numero = scanner.nextLine();
        Conta conta = contaRepository.buscarPorNumero(numero);
        
        if (conta == null) {
            System.out.println("Conta não encontrada!");
            return;
        }
        
        System.out.print("Valor do saque: R$ ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        
        try {
            conta.sacar(valor);
            System.out.println("Saque realizado com sucesso!");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private static void realizarTransferencia() {
        System.out.print("Conta origem: ");
        String origem = scanner.nextLine();
        System.out.print("Conta destino: ");
        String destino = scanner.nextLine();
        System.out.print("Valor: R$ ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        
        Conta contaOrigem = contaRepository.buscarPorNumero(origem);
        Conta contaDestino = contaRepository.buscarPorNumero(destino);
        
        try {
            transacaoService.transferir(contaOrigem, contaDestino, valor);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private static void realizarPix() {
        System.out.print("Número da conta: ");
        String numero = scanner.nextLine();
        System.out.print("Chave PIX: ");
        String chave = scanner.nextLine();
        System.out.print("Valor: R$ ");
        double valor = scanner.nextDouble();
        scanner.nextLine();
        
        Conta conta = contaRepository.buscarPorNumero(numero);
        
        try {
            transacaoService.realizarPix(conta, chave, valor);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
    
    private static void consultarSaldo() {
        System.out.print("Número da conta: ");
        String numero = scanner.nextLine();
        Conta conta = contaRepository.buscarPorNumero(numero);
        
        if (conta == null) {
            System.out.println("Conta não encontrada!");
            return;
        }
        
        System.out.println("Saldo: R$ " + String.format("%.2f", conta.getSaldo()));
    }
    
    private static void exibirExtrato() {
        System.out.print("Número da conta: ");
        String numero = scanner.nextLine();
        Conta conta = contaRepository.buscarPorNumero(numero);
        
        if (conta == null) {
            System.out.println("Conta não encontrada!");
            return;
        }
        
        conta.exibirExtrato();
    }
    
    private static String gerarNumeroConta() {
        return String.format("%04d-%d", 
            contaRepository.listarTodas().size() + 1,
            (int)(Math.random() * 10)
        );
    }
}