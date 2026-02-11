import domain.model.Pet;
import domain.validators.PetValidator;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    Scanner sc = new Scanner(System.in);
    String escolha;


     void main() throws IOException {

        menu();

         System.out.println("Digite seu nome: ");
         String nome = sc.nextLine();
         Pet pet = new Pet();
         pet.setNome(nome);
         PetValidator.validate(pet);

        try (FileReader reader = new FileReader("Sistema_de_Cadastros_de_Pets/src/formulario.txt")) {
            BufferedReader br = new BufferedReader(reader);

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
                sc.nextLine();
            }
        }



    }

    public void menu() {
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
                return;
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
    }
}
