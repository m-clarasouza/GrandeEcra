package BibliotecaFuncoes;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesBasicas.*;
import static BibliotecaFuncoes.FuncoesCliente.*;

public class MenuCliente {
    public static void menuCliente() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcaoCliente=0;

        do {

            System.out.println("\n-=========== MENU CLIENTE ===========");
            System.out.println("Seja bem-vindo!!!\nPara continuar, selecione uma das opções a seguir:");
            System.out.println("\n1. Novo registro");
            System.out.println("2. Consultar cartaz cinematográfico");
            System.out.println("3. Pesquisar filmes");
            System.out.println("4. Visualizar mapa de uma sala");
            System.out.println("5. Reservar bilhetes");
            System.out.println("6. Recomendar filmes");
            System.out.println("7. Quiz cinematográfico");
            System.out.println("0. Voltar");
            System.out.print("\nIntroduza o número da opção que deseja: ");
            opcaoCliente=lerInteiro(input);


            switch (opcaoCliente){

                case 1:
                    novoRegistro();
                    break;

                case 2:
                    consultarCartaz();
                    break;

                case 3:
                    pesquisarFilmes();
                    break;

                case 4:
                    mapaSala();
                    break;

                case 5:
                    reservarBilhetes();
                    break;

                case 6:
                    System.out.println("\n*** ADICIONE AS SEGUINTES INFORMAÇÕES *** ");
                    recomendarFilmes();
                    break;

                case 7:
                    quiz();
                    break;

                case 0:
                    System.out.println("\nVoltar ao menu inicial...\n");
                    break;

                default:
                    System.out.println("\nOpção inválida: " + opcaoCliente + "\n");
                    input.nextLine();
                    enter();
                    break;
            }

        }while (opcaoCliente!=0);

    }

}

