public class TransacaoService {
    
    public void transferir(Conta contaOrigem, Conta contaDestino, double valor) {
        if (contaOrigem == null || contaDestino == null) {
            throw new IllegalArgumentException("Contas inválidas");
        }
        
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        
        contaOrigem.sacar(valor);
        contaDestino.depositar(valor);
        
        contaOrigem.registrarTransacao(
            TipoTransacao.TRANSFERENCIA,
            valor,
            "Transferência para conta " + contaDestino.getNumeroConta()
        );
        
        contaDestino.registrarTransacao(
            TipoTransacao.TRANSFERENCIA,
            valor,
            "Transferência recebida de conta " + contaOrigem.getNumeroConta()
        );
        
        System.out.println("Transferência realizada com sucesso!");
    }
    
    public void realizarPix(Conta contaOrigem, String chavePix, double valor) {
        // Simulação de PIX
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        
        contaOrigem.sacar(valor);
        contaOrigem.registrarTransacao(
            TipoTransacao.PIX,
            valor,
            "PIX para chave: " + chavePix
        );
        
        System.out.println("PIX de R$ " + String.format("%.2f", valor) + " realizado com sucesso!");
    }
}