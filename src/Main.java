import br.com.controlerlivros.Livro;
import br.com.controlerlivros.Biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Biblioteca arrayLivro = new Biblioteca();
        Scanner s = new Scanner(System.in);
        String opcao = "";


        while(!opcao.equals("0")) {

            System.out.println(
                "Escolha uma opção\n" +
                "1 - Adicionar Livro\n" +
                "2 - Listar Livros\n" +
                "0 - PARAR\n"
            );

            opcao = s.nextLine();

            switch (opcao) {
                case "1":
                    System.out.println("Digite o titulo do Livro: ");
                    String tituloLivro = s.nextLine();

                    System.out.println("Digite o autor do Livro: ");
                    String autorLivro = s.nextLine();

                    Livro novoLivro = new Livro(tituloLivro, autorLivro);

                    arrayLivro.adicionarLivro(novoLivro);

                    System.out.println("Sucesso: Livro '" + novoLivro.getTitulo() + "' adicionado!");
                    break;

                case "2":
                    System.out.println("Listando livros:\n");
                    arrayLivro.listarLivros();
                    System.out.println("\n");
                    break;
                case "0":
                    System.out.println("Programa encerrado. Até logo!");

                    //encerra o scanner
                    s.close();
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.\n");
                    break;
            }
        }
    }
}
