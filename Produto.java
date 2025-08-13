package ExercíciosGetESet;

public class Produto {

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco > 0 ? preco : 0;
    }

    public void aplicarDesconto(double percentual) {
        double desconto = preco * percentual / 100;
        preco = preco - desconto;
        if (preco < 0) preco = 0; 
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}

