@Getter
@Setter
public class ContaPoupanca extends Conta {
    private double taxaRendimento;
    
    public ContaPoupanca(String numeroConta, Cliente titular) {
        super(numeroConta, titular);
        this.taxaRendimento = 0.005; // 0.5% ao mês
    }
    
    @Override
    public void calcularRendimento() {
        double rendimento = this.saldo * this.taxaRendimento;
        this.saldo += rendimento;
        registrarTransacao(TipoTransacao.RENDIMENTO, rendimento, "Rendimento mensal da poupança");
        System.out.println("Rendimento aplicado: R$ " + String.format("%.2f", rendimento));
    }
}