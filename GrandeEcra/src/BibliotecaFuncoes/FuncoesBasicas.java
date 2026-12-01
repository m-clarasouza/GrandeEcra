package BibliotecaFuncoes;

import java.io.*;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesCliente.apresentarFilme;

public class FuncoesBasicas {


    public static int contarColunasFicheiro(String caminho, String separador) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        String cabecalho = sc.nextLine();
        String[] cabecalhoSeparado = cabecalho.split(separador);

        return cabecalhoSeparado.length;
    }

    public static String[][] criarMatriz(String caminhoFicheiro, String separador) throws FileNotFoundException {
        File ficheiro = new File(caminhoFicheiro);
        int totalLinhas = 0;
        int totalColunas = 0;
        try {
            // contar linhas e descobrir o número de colunas
            Scanner leitor = new Scanner(ficheiro);
            if (leitor.hasNextLine()) {
                String cabecalho = leitor.nextLine().trim();
                totalColunas = cabecalho.split(separador).length;
                while (leitor.hasNextLine()) {
                    String linha = leitor.nextLine();
                    if (!linha.isEmpty()) {
                        totalLinhas++;
                    }
                }
            }
            leitor.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public static String[][] ficheiroMatriz(String caminho, String separador) throws FileNotFoundException {
//vitor, com cabeçalho
        int numeroLinhasFicheiro = contarLinhasFicheiro(caminho);
        int numeroColunasFicheiro = contarColunasFicheiro(caminho, separador);

        String[][] matrizMusicas = new String[numeroLinhasFicheiro][numeroColunasFicheiro];

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int linhaPreencher = 0;

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(separador);

            for (int i = 0; i < linhaSeparada.length; i++) {
                matrizMusicas[linhaPreencher][i] = linhaSeparada[i];
            }

            linhaPreencher++;
        }

        sc.close();

        return matrizMusicas;
    }

    public static int contarLinhasFicheiro(String caminho) throws FileNotFoundException {
        //VITOR
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int numeroLinhas = 0;

        while (sc.hasNextLine()) {
            numeroLinhas++;
            sc.nextLine();
        }

        return numeroLinhas;
    }

    public static String[][] ficheiroMatrizSemCabecalho(String caminho, String separador) throws FileNotFoundException {
        int numeroLinhasFicheiro = contarLinhasFicheiro(caminho);
        int numeroColunasFicheiro = contarColunasFicheiro(caminho, separador);

        String[][] matrizMusicas = new String[numeroLinhasFicheiro - 1][numeroColunasFicheiro];

        // System.out.println("Linhas: "+matrizMusicas.length);
        // System.out.println("Colunas: "+matrizMusicas[0].length);

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        // Avançar cabeçalho
        sc.nextLine();

        int linhaPreencher = 0;

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(separador);

            for (int i = 0; i < linhaSeparada.length; i++) {
                matrizMusicas[linhaPreencher][i] = linhaSeparada[i];
            }

            linhaPreencher++;
        }

        return matrizMusicas;
    }


    public static void pesquisarFilmes() throws FileNotFoundException {

        String[][] matriz = ficheiroMatriz("Files/GrandeEcra_Filmes.csv", ";");

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o género que quer pesquisar:");
        String generoProcurado = sc.nextLine().trim();

        boolean encontrado = false;

        for (int i = 1; i < matriz.length; i++) {

            if (matriz[i] == null || matriz[i].length < 8) {
                continue;
            }

            String titulo = matriz[i][1];
            String genero = matriz[i][2];
            String realizador = matriz[i][3];
            String ano = matriz[i][4];
            String duracao = matriz[i][5];
            String idadeMinima = matriz[i][6];
            String classificacao = matriz[i][7];

            if (genero.equalsIgnoreCase(generoProcurado)) {

                apresentarFilme(titulo, realizador, ano, duracao, idadeMinima, classificacao);

                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Não foram encontrados filmes.");
        }
    }

    public static int obterIndiceFila(String letra) {
        String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};

        for (int i = 0; i < letras.length; i++) {
            if (letras[i].equalsIgnoreCase(letra)) {
                return i;
            }
        }
        return -1;
    }

    public static void guardarMatrizSala(String caminho, String[][] matriz) throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(new File(caminho));

        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i] != null) {
                for (int j = 0; j < matriz[i].length; j++) {
                    pw.print(matriz[i][j]);
                    if (j < matriz[i].length - 1) {
                        pw.print(";");
                    }
                }
                pw.println();
            }
        }

        pw.close();
    }
}



