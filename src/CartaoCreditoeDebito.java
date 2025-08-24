import java.util.Date;

public class CartaoCreditoeDebito {

    private int numeroDoCartao;

    private String Nomedotitular;

    private Date vencimento;



    public CartaoCreditoeDebito(Date vencimento, String nomedotitular, int numeroDoCartao) {
        this.vencimento = vencimento;
        this.Nomedotitular = nomedotitular;
        this.numeroDoCartao = numeroDoCartao;
    }

    public void exibirCartao() {
        System.out.println("Número: " + numeroDoCartao);
        System.out.println("Titular: " + Nomedotitular);
        System.out.println("Vencimento: " + vencimento);
    }

}




