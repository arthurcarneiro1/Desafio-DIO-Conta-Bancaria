public abstract class Conta { 
    import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public abstract class Conta {
    protected String numeroConta;
    protected double saldo;
    protected Cliente titular;
    protected List<Transacao> historico;
    
    public Conta(String numeroConta, Cliente titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = 0.0;
        this.historico = new ArrayList<>();
    }
    
    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        this.saldo += valor;
        registrarTransacao(TipoTransacao.DEPOSITO, valor, "Depósito realizado");
    }
    
    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        if (valor > this.saldo) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        this.saldo -= valor;
        registrarTransacao(TipoTransacao.SAQUE, valor, "Saque realizado");
    }
    
    protected void registrarTransacao(TipoTransacao tipo, double valor, String descricao) {
        Transacao transacao = new Transacao(tipo, valor, LocalDateTime.now(), descricao);
        this.historico.add(transacao);
    }
    
    public abstract void calcularRendimento();
    
    public void exibirExtrato() {
        System.out.println("========================================");
        System.out.println("EXTRATO BANCÁRIO");
        System.out.println("Conta: " + numeroConta);
        System.out.println("Titular: " + titular.getNome());
        System.out.println("Saldo: R$ " + String.format("%.2f", saldo));
        System.out.println("========================================");
        System.out.println("HISTÓRICO DE TRANSAÇÕES:");
        for (Transacao t : historico) {
            System.out.println(t);
        }
        System.out.println("========================================");
    }
}
}