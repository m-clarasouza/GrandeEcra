package BibliotecaFuncoes;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesAdmin.*;
import static BibliotecaFuncoes.FuncoesBasicas.*;

public class MenuAdmin {
    public static void menuAdmin() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        int opcaoAdmin;

        do {

            System.out.println("\n-=========== MENU ADMINISTRAÇÃO ===========");
            System.out.println("1. Consultar ficheiros");
            System.out.println("2. Estatisticas gerais de vendas");
            System.out.println("3. Receita por sala");
            System.out.println("4. Receita por filme");
            System.out.println("5. Top 3 filmes com maior receita");
            System.out.println("6. Resetar lotacao de uma sala");
            System.out.println("0. Voltar");
            System.out.println("\nOpção: ");
            opcaoAdmin=lerInteiro(input);

            switch (opcaoAdmin){

                case 1:
                    consultarFicheiros();
                    break;

                case 2:
                    estatVendas();
                    break;

                case 3:
                    receitaSala();
                    break;

                case 4:
                    receitaFilme();
                    break;

                case 5:
                    topTresfilmesMaiorReceita();
                    break;

                case 6:
                    resetarSala();
                    break;

                case 0:
                    System.out.println("\nVoltar ao menu inicial...\n");
                    break;

                default:
                    System.out.println("\nOpção inválida: " + opcaoAdmin + "\n");
                    input.nextLine();
                    enter();
                    break;
            }

        }while (opcaoAdmin!=0);

    }
}

