package ExercíciosGetESet;

public class Main2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Produto produto = new Produto("Camiseta", 100.00);

	        System.out.println("Nome: " + produto.getNome());
	        System.out.println("Preço original: " + produto.getPreco());

	        produto.aplicarDesconto(20);

	        System.out.println("Preço com desconto: " + produto.getPreco());
	    }

	}


