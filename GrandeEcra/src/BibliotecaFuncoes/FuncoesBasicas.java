package BibliotecaFuncoes;

import java.io.*;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesCliente.apresentarFilme;

public class FuncoesBasicas {

    /**
     * Contar o número de colunas de um ficheiro, com base na primeira linha
     * @param caminho Caminho do ficheiro
     * @param separador Caráter entre colunas
     * @return Quantidade de colunas da primeira linha
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado
     */
    public static int contarColunasFicheiro(String caminho, String separador) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int colunas = 0;
        if (sc.hasNextLine()){
            String cabecalho = sc.nextLine();
            String[] cabecalhoSeparado = cabecalho.split(separador);
            colunas = cabecalhoSeparado.length;
        }
        sc.close();
        return colunas;
    }

    /**
     * Passa o conteúdo do ficheiro selecionado para uma matriz de strings
     * @param caminho Caminho do ficheiro para ser lido
     * @param separador Caráter que separa as colunas
     * @return Matriz com tudo do ficheiro (linhas e colunas)
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado
     */
    public static String[][] ficheiroMatriz(String caminho, String separador) throws FileNotFoundException {
    //atividade em sala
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

    /**
     * Contar número total de linha de um determinado ficheiro
     * @param caminho caminho do ficheiro
     * @return Total de linhas lidas
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado
     */
    public static int contarLinhasFicheiro(String caminho) throws FileNotFoundException {
        //atividade em aula
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int numeroLinhas = 0;

        while (sc.hasNextLine()) {
            numeroLinhas++;
            sc.nextLine();
        }
        sc.close();
        return numeroLinhas;
    }

    /**
     * Pesquisar os filmes do género que foi digitado
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado
     */
    public static void pesquisarFilmes() throws FileNotFoundException {

        String[][] matriz = ficheiroMatriz("GrandeEcra/Files/GrandeEcra_Filmes.csv", ";");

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

    /**
     * Converter a letra de uma fila no índice numérico.
     * @param letra letra da fila.
     * @return Fila de 0 a 11 ou -1 for inválido.
     */
    public static int indiceFila(String letra) {
        String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};

        for (int i = 0; i < letras.length; i++) {
            if (letras[i].equalsIgnoreCase(letra)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Guardar uma matriz da sala separado por ponto e vírgula.
     * @param caminho caminho do ficheiro
     * @param matriz estado atual dos lugares
     * @throws FileNotFoundException Caso não seja possível escrever no ficheiro.
     */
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

    /**
     * Pausa a execução na consola até o utilizador pressionar a tecla ENTER.
     */
    public static void enter() {
        Scanner input = new Scanner(System.in);
        System.out.print("\nPressione ENTER para continuar...");
        input.nextLine();
    }

    /**
     * Lê e imprime o conteúdo de um ficheiro.
     *
     * @param caminho Caminho do ficheiro.
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void imprimirFicheiro(String caminho) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
        sc.close();
    }
    /**
     * Imprime o mapa da sala selecionada com filas e lugares (letras e números).
     *
     * @param nomeSala Nome da sala.
     * @param matriz estados dos lugares.
     */
    public static void imprimirMapaSala(String nomeSala, String[][] matriz) {
        String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};

        System.out.println("\n  " + nomeSala);
        System.out.println("      ECRA");
        System.out.println("  ================");

        if (matriz.length > 0 && matriz[0] != null) {
            System.out.print("    ");
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print((j + 1) + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i] != null) {
                System.out.print(letras[i] + "   ");
                for (int j = 0; j < matriz[i].length; j++) {
                    if (matriz[i][j].equals("1")) {
                        System.out.print("X ");
                    } else {
                        System.out.print("O ");
                    }
                }
                System.out.println();
            }
        }
    }
    public static int lerInteiro(Scanner input) {
        if (input.hasNextInt()) {
            return input.nextInt();
        }
        input.next();
        return -1;
    }
}



