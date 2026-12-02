import java.io.FileNotFoundException;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesAdmin.sair;
import static BibliotecaFuncoes.FuncoesAdmin.validarLoginAdmin;
import static BibliotecaFuncoes.FuncoesBasicas.*;
import static BibliotecaFuncoes.MenuAdmin.menuAdmin;
import static BibliotecaFuncoes.MenuCliente.menuCliente;

public class MenuInicial {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        int opcaoInicial;

        do {
            System.out.println("\n=========== MENU GRANDE ECRÃ ===========");
            System.out.println("Grandes histórias merecem um grande ecrã.");
            System.out.println("\n1 - ADMINISTRADOR");
            System.out.println("2 - CLIENTE");
            System.out.println("0 - SAIR");
            System.out.print("Introduza o número da opção que deseja: ");
            opcaoInicial = lerInteiro(input);

            switch (opcaoInicial){
                case 1:
                    System.out.println("\n**** ACESSAR COM LOGIN E SENHA ****");
                    if (validarLoginAdmin(input)) {
                        menuAdmin();
                    } else {
                        System.out.println("Credenciais inválidas.");
                        enter();
                    }
                    break;
                    
                case 2:
                    menuCliente();
                    break;

                case 0:
                    System.out.println("Até o próximo filme :)");
                    sair();
                    break;

                default:
                    System.out.println("\nOpção Inválida: " + opcaoInicial + "\n");
                    input.nextLine();
                    enter();
                    break;

            }

        }while (opcaoInicial != 0);

    }

}



