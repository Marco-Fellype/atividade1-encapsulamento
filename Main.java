package ExercíciosGetESet;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa();

        pessoa.setNome("João");
        pessoa.setIdade(25);

        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("Idade: " + pessoa.getIdade());

        pessoa.exibirInfo();
        
        pessoa.setIdade(-5);
    }
}
