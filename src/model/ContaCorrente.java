@Getter
@Setter
public class ContaCorrente extends Conta {
    private double limite;
    private double taxaManutencao;
    
    public ContaCorrente(String numeroConta, Cliente titular, double limite) {
        super(numeroConta, titular);
        this.limite = limite;
        this.taxaManutencao = 10.0;
    }
    
    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor deve ser positivo");
        }
        if (valor > (this.saldo + this.limite)) {
            throw new IllegalArgumentException("Valor excede saldo + limite");
        }
        this.saldo -= valor;
        registrarTransacao(TipoTransacao.SAQUE, valor, "Saque em conta corrente");
    }
    
    @Override
    public void calcularRendimento() {
        // Conta corrente não tem rendimento, aplica taxa de manutenção
        this.saldo -= taxaManutencao;
        registrarTransacao(TipoTransacao.TAXA, taxaManutencao, "Taxa de manutenção");
    }
    
    public void cobrarTaxa() {
        if (this.saldo >= taxaManutencao) {
            this.saldo -= taxaManutencao;
            registrarTransacao(TipoTransacao.TAXA, taxaManutencao, "Taxa de manutenção mensal");
        }
    }
}