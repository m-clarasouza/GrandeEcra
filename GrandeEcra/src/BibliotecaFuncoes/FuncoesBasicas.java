package BibliotecaFuncoes;

import java.io.*;
import java.util.Scanner;

public class FuncoesBasicas {


    public static int contarColunasFicheiro(String caminho, String separador) throws FileNotFoundException {

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        String cabecalho = sc.nextLine();
        String[] cabecalhoSeparado = cabecalho.split(separador);

        return cabecalhoSeparado.length;
    }


    private static int contarLinhas(String caminho) throws FileNotFoundException {
        // carregar e ler o ficheiro
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        // começamos a contagem a 0
        int contagemLinhas = 0;

        // enquanto houver linhas no ficheiro, ele conta uma linha
        while (sc.hasNextLine()) {
            sc.nextLine();
            contagemLinhas++;
        }

        // o resultado é o número total das linhas
        return contagemLinhas;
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
//vitor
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

        public static String[][] ficheiroMatrizCabecalho(String caminho) throws FileNotFoundException {
            // 1. PRIMEIRA PASSAGEM: contar quantas linhas e colunas o ficheiro tem
            File ficheiro = new File(caminho);
            Scanner leitorLinhas = new Scanner(ficheiro);

            int numLinhas = 0;
            int numColunas = 0;

            while (leitorLinhas.hasNextLine()) {
                String linha = leitorLinhas.nextLine();

                // Se a linha não estiver vazia, contamos a linha
                if (!linha.trim().isEmpty()) {
                    numLinhas++;
                    // Contamos as colunas dividindo pelo separador ;
                    String[] colunas = linha.split(";");
                    numColunas = colunas.length;
                }
            }
            leitorLinhas.close();

            // Criamos a matriz com o tamanho exato descoberto no ficheiro
            String[][] matriz = new String[numLinhas][numColunas];

            // 2. SEGUNDA PASSAGEM: ler o ficheiro de novo e preencher a matriz
            Scanner leitorDados = new Scanner(ficheiro);
            int i = 0;

            while (leitorDados.hasNextLine()) {
                String linha = leitorDados.nextLine();

                if (!linha.trim().isEmpty()) {
                    // .split(";") parte a linha do CSV num array de posições
                    String[] colunas = linha.split(";");

                    for (int j = 0; j < colunas.length; j++) {
                        matriz[i][j] = colunas[j];
                    }
                    i++; // Passa para a próxima linha da matriz
                }
            }
            leitorDados.close();

            // Devolve a matriz pronta a ser usada
            return matriz;
        }
    }

