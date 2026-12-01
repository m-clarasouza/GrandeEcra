package BibliotecaFuncoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.lang.classfile.attribute.SourceDebugExtensionAttribute;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesBasicas.*;

public class FuncoesCliente {

    public static void novoRegistro() {
        Scanner input = new Scanner(System.in);

        System.out.println("NOVO REGISTRO - GRANDE ECRÃ");
        System.out.print(">Nome: ");
        String nome = input.nextLine();

        System.out.print(">Contacto: ");
        int contacto = input.nextInt();
        input.nextLine(); //limpeza

        System.out.print(">Email: ");
        String email = input.nextLine();

        System.out.println("Cliente inserido com sucesso! ;)");
        System.out.println("\nNome: " + nome);
        System.out.println("Contacto: " + contacto);
        System.out.println("Email: " + email);
    }
    public static void consultarCartaz() throws FileNotFoundException {
        File consultarCartaz = new File("GrandeEcra/Files/GrandeEcra_Cartaz.txt");
        Scanner sc = new Scanner(consultarCartaz);

        System.out.println("========FILMES EM CARTAZ=========");

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }
    }
    public static void apresentarFilme(String titulo, String realizador, String ano, String duracao, String idadeMinima, String classificacao) {

        System.out.println("- " + titulo + " | " + realizador + " | " + ano +
                " | " + duracao + " min | " + idadeMinima + "+ | " + classificacao);
    }
    public static void mapaSala() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nESCOLHA QUAL MAPA DESEJA VISUALIZAR");
        System.out.println("1. Sala Mar");
        System.out.println("2. Sala Sol");
        System.out.println("3. Sala Terra");
        System.out.print("Qual sala deseja escolher? ");
        int opcao = sc.nextInt();

        String nomeSala = "";
        String caminho = "";

        if (opcao == 1) {
            nomeSala = "Sala Mar";
            caminho = "Files/Sala_Mar.csv";
        } else if (opcao == 2) {
            nomeSala = "Sala Sol";
            caminho = "Files/Sala_Sol.csv";
        } else if (opcao == 3) {
            nomeSala = "Sala Terra";
            caminho = "Files/Sala_Terra.csv";
        } else {
            System.out.println("Sala inválida.");
            return;
        }

        String[][] matriz = ficheiroMatriz(caminho, ";");
        String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};

        int ocupados = 0;
        int livres = 0;
        int totalLugares = 0;

        // Conta livres ("0") e ocupados ("1") a partir da linha 0 (sem cabeçalho)
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i] == null) {
                continue;
            }
            for (int j = 0; j < matriz[i].length; j++) {
                String valor = matriz[i][j].trim();
                if (valor.equals("0")) {
                    livres++;
                    totalLugares++;
                } else if (valor.equals("1")) {
                    ocupados++;
                    totalLugares++;
                }
            }
        }

        // Cabeçalho do mapa
        System.out.println("\n  " + nomeSala);
        System.out.println("      Ecrã");
        System.out.println("  ================");

        // Números das colunas (lugares a partir de 1)
        if (matriz.length > 0 && matriz[0] != null) {
            System.out.print("    ");
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print((j + 1) + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i] == null) {
                continue;
            }

            System.out.print(letras[i] + "   ");

            for (int j = 0; j < matriz[i].length; j++) {
                String valor = matriz[i][j].trim();
                if (valor.equals("1")) {
                    System.out.print("X ");
                } else {
                    System.out.print("O ");
                }
            }
            System.out.println();
        }

        double taxaOcupado = 0.0;
        if (totalLugares > 0) {
            taxaOcupado = (ocupados * 100.0) / totalLugares;
        }

        System.out.println("\nO - Disponível | X - Ocupado");
        System.out.println("Lotação: " + totalLugares + " | Disponiveis: " + livres + " | Ocupados: " + ocupados);
        System.out.println("Taxa de ocupação: " + taxaOcupado + "%");
    }

    public static void reservarBilhetes() throws FileNotFoundException{
    Scanner sc = new Scanner(System.in);

    String nomeSala= "";
    String caminho = "";

        System.out.println("\nRESERVAR BILHETES");
        System.out.println("1. Sala Mar");
        System.out.println("2. Sala Sol");
        System.out.println("3. Sala Terra");
        System.out.println("Escolha a sala: ");
        int opcao = sc.nextInt();

        switch (opcao){
            case 1:
                nomeSala = "Mar";
                caminho = "GrandeEcra/Files/Sala_Mar.csv";
                break;
            case 2:
                nomeSala = "Sol";
                caminho = "GrandeEcra/Files/Sala_Sol.csv";
                break;
            case 3:
                nomeSala = "Terra";
                caminho = "GrandeEcra/Files/Sala_Terra.csv";
                break;
            default:
                System.out.println("Sala inválida.");
                break;
        }
            boolean salaValida=true;

        if (salaValida){
            String[][]matriz = ficheiroMatriz(caminho, ";");
            String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};
        }

    }

    public static void recomendarFilmes() {

    }

    public static void quiz() {

    }
}