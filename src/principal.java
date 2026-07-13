import java.util.ArrayList;
import java.util.Scanner;

public class principal {

    private final Scanner input = new Scanner(System.in);

    ArrayList<Livro> livros = new ArrayList<Livro>();

    public void exibeMenu() {

        var opcao = 1;

        while (opcao != 0) {

            System.out.println("""
                    ** MENU **
                    
                    1° Adicionar livro
                    2° Listar livro
                    3° Buscar por titulo
                    4° Emprestar livro
                    5° Devolver livro
                    6° Remover livro    
                    0° Sair
                    """);
            opcao = input.nextInt();
            input.nextLine();

            switch (opcao) {
                case 1:
                    adicionarLivro();
                    break;
                case 2:
                    listarLivro();
                    break;
                case 3:
                    buscarPorTitulo();
                    break;
                case 4:
                    emprestarLivro();
                    break;
                case 5:
                    devolverLivro();
                    break;
                case 6:
                    removerLivro();
                    break;
                case 0:
                    System.out.println("Sistema parou!!");
                    break;
                default:
                    System.out.println("Insira uma opção válida!!");
            }
        }
    }

    private void adicionarLivro() {

        System.out.println("Digite o titulo do livro: ");
        String nome = input.nextLine();
        System.out.println("Digite o ano do livro: ");
        String ano = input.nextLine();
        System.out.println("Digite o autor do livro: ");
        String autor = input.nextLine();

        livros.add(new Livro(nome, autor, ano));
    }

    private void listarLivro() {
        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    private void buscarPorTitulo() {

        System.out.println("Digite o titulo do livro que deseja buscar: ");
        String titulo = input.nextLine();

        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println(livro);
                return;
            }
        }
        System.out.println("Livro não encontrado!!");
    }

    private void emprestarLivro() {
        System.out.println("Qual o titulo do livro que deseja emprestar: ");
        String titulo = input.nextLine();

        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                if (livro.isDisponivel()) {
                    livro.emprestar();
                    System.out.println(livro);
                    System.out.println("Livro emprestado!!");
                    return;
                } else {
                    System.out.println("Livro já emprestado!!");
                    return;
                }
            }
        }
        System.out.println("Livro não encontrado!!");
    }

    private void devolverLivro() {
        System.out.println("Qual livro deseja devolver: ");
        String titulo = input.nextLine();
        for (Livro livro : livros) {

                if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                    if (livro.isDisponivel()) {
                        System.out.println("Livro já está disponível!!");
                        return;
                    }else{
                        livro.devolver();
                        System.out.println("Livro devolvido com sucesso!!");
                        return;
                    }
                }
        }
        System.out.println("livro não encontrado!!");
    }

    private void removerLivro() {
        System.out.println("Qual livro deseja remover: ");
        String titulo = input.nextLine();

        for (Livro livro : livros) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                livros.remove(livro);
                System.out.println("Livro removido com sucesso!!");
                return;
            }
        }
        System.out.println("Livro não encontrado!!");
    }

    private void listarLivroDisponivel(){
        for (Livro livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println(livro);
            }
        }
    }

    private void listarLivroEmprestado(){
        for (Livro livro : livros) {
            if (!livro.isDisponivel()) {
                System.out.println(livro);
            }
        }
    }
}
