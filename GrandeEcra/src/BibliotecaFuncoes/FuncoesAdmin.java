package BibliotecaFuncoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FuncoesAdmin {

    public static void consultarFicheiros() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int subMenu = sc.nextInt();
        String caminho = "";

        System.out.println("\nSELECIONE O FICHEIRO QUE PRETENDE CONSULTAR");
        System.out.println("1. Bilhetes");
        System.out.println("2. Cartaz");
        System.out.println("3. Filmes");
        System.out.println("4. Quiz");
        System.out.println("5. Sala Mar");
        System.out.println("6. Sala Sol");
        System.out.println("7. Sala Terra");
        System.out.println("8. Login");
        System.out.println("9. Copyright");
        System.out.println("0. Voltar");
        System.out.println("\nOpção: ");

        switch (subMenu) {

            case 1:
                caminho = "GrandeEcra/Files/GrandeEcra_Bilhetes.csv";
                break;

            case 2:
                caminho = "GrandeEcra/Files/GrandeEcra_Cartaz.txt";
                break;

            case 3:
                caminho = "GrandeEcra/Files/GrandeEcra_Filmes.csv";
                break;

            case 4:
                caminho = "GrandeEcra/Files/GrandeEcra_Quiz.csv";
                break;

            case 5:
                caminho = "GrandeEcra/Files/Sala_Mar.csv";
                break;

            case 6:
                caminho = "GrandeEcra/Files/Sala_Sol.csv";
                break;

            case 7:
                caminho = "GrandeEcra/Files/Sala_Terra.csv";
                break;

            case 8:
                caminho = "GrandeEcra/Files/GrandeEcra_AdminLogin.csv";
                break;

            case 9:
                caminho = "GrandeEcra/Files/GrandeEcra_Copyright.txt";
                break;

            case 0:
                System.out.println("\nVoltar\n");
                break;

            default:
                System.out.println("\nOpção inválida: " + subMenu + "\n");
        }
        File ficheiro = new File(caminho);
        Scanner leitorFicheiro = new Scanner(ficheiro);

        System.out.println("\n--- CONTEÚDO DO FICHEIRO ---");
        while (leitorFicheiro.hasNextLine()) {
            String linha = leitorFicheiro.nextLine();
            System.out.println(linha);
        }

        leitorFicheiro.close();

    }


    public static void estatVendas() {

    }

    public static void receitaSala() {

    }

    public static void receitaFilme() {

    }

    public static void topTresfilmesMaiorReceita() {

    }

    public static void resetarSala() {

    }
}



