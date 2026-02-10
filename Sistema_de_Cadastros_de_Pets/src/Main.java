import java.util.Scanner;

public class Main {

    Scanner sc = new Scanner(System.in);
    String escolha;

    void main() {

        menu();





    }

    public int menu() {
        System.out.println("""
                [1] - Cadastrar novo Pet
                [2] - Alterar dados de algum Pet
                [3] - Deletar um Pet cadastrado
                [4] - Listar todos os Pets cadastrados
                [5] - Listar Pets por algum criterio (idade, nome, raça)
                [6] - Sair""");
        System.out.print("Digite sua Escolha: ");

        escolha = sc.nextLine();

        int opcao;
        try {
            opcao = Integer.parseInt(escolha);
        } catch (Exception e) {
            opcao = 0;
        }

        switch (opcao) {
            case 1, 2, 3, 4, 5: {
                System.out.println("-=-=-=-==-=-=--==-=-=---=-=-=-=-");
                return opcao;
            }
            case 6: {
                System.out.println("Saindo...");
                break;
            }
            default: {
                System.out.println("Escolha errada.");
                System.out.println("-=-=-=-==-=-=--==-=-=---=-=-=-=-");
                menu();
            }
        }
        return 0;
    }
}
