public class ContaRepository {
    private List<Conta> contas;
    
    public ContaRepository() {
        this.contas = new ArrayList<>();
    }
    
    public void salvar(Conta conta) {
        contas.add(conta);
    }
    
    public Conta buscarPorNumero(String numeroConta) {
        return contas.stream()
            .filter(c -> c.getNumeroConta().equals(numeroConta))
            .findFirst()
            .orElse(null);
    }
    
    public List<Conta> listarTodas() {
        return new ArrayList<>(contas);
    }
    
    public List<Conta> buscarPorCliente(String cpf) {
        return contas.stream()
            .filter(c -> c.getTitular().getCpf().equals(cpf))
            .collect(Collectors.toList());
    }
}