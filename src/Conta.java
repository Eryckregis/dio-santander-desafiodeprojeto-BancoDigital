
public abstract class Conta implements IConta {

    private static final int AGENCIA_PADRAO = 1564;
    private static int SEQUENCIAL = 786965439;
    private static int DIGITO = 9;

    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;


    public Conta(Cliente cliente) {
        this.agencia = Conta.AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
    }

    @Override
    public void sacar(double valor) {
        saldo -= valor;
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
    }

    @Override
    public void transferir(double valor, IConta contaDestino) {
        this.sacar(valor);
        contaDestino.depositar(valor);
    }

    @Override
    public void exibirSaldo() {
        System.out.printf("saldo disponivel na conta: %.2f ", saldo);
    }

    @Override
    public void exibirCartao() {
        System.out.printf("Dados do seu cartão: ");


    }


    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void imprimirInfosComuns() {
        System.out.println(String.format("Titular: %s", this.cliente.getNome()));
        System.out.println(String.format("Agencia: %d ", this.agencia));
        System.out.println(String.format("Numero: %d - %d ", this.numero,  this.DIGITO));
        System.out.println(String.format("Saldo: %.2f", this.saldo));
    }
}

