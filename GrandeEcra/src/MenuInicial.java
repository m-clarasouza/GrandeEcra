import BibliotecaFuncoes.MenuAdmin;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesAdmin.saidaPrograma;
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
            System.out.println("Opção: ");
            opcaoInicial = lerInteiro(input);

            switch (opcaoInicial){
                case 1:
                    if (validarLoginAdmin(input)) {
                        menuAdmin();
                    } else {
                        System.out.println("Credenciais inválidas. A regressar ao menu inicial.");
                        input.nextLine();
                        enter();
                    }
                    break;
                    
                case 2:
                    menuCliente();
                    //se selecionar adimin
                    // exibir menuCliente()
                    break;

                case 0:
                    System.out.println("Até o próximo filme :)");
                    saidaPrograma();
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



