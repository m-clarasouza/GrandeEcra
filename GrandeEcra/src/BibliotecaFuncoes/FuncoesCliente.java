package BibliotecaFuncoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesBasicas.*;

public class FuncoesCliente {

    /**
     * Faz um novo registro de um cliente
     */
    public static void novoRegistro() {
        Scanner input = new Scanner(System.in);

        System.out.println("NOVO REGISTRO - GRANDE ECRÃ");
        System.out.print(">Nome: ");
        String nome = input.nextLine();

        System.out.print(">Contacto: ");
        int contacto = lerInteiro(input);
        input.nextLine(); //limpeza

        System.out.print(">Email: ");
        String email = input.nextLine();

        System.out.println("\nCliente inserido com sucesso! ;)");
        System.out.println("Nome: " + nome);
        System.out.println("Contacto: " + contacto);
        System.out.println("Email: " + email);

        enter();
    }

    /**
     * Lê e imprime o cartaz
     *
     * @throws FileNotFoundException
     */
    public static void consultarCartaz() throws FileNotFoundException {
        String caminho = ("GrandeEcra/Files/GrandeEcra_Cartaz.txt");
        System.out.println("========FILMES EM CARTAZ=========");
        imprimirFicheiro(caminho);

        enter();
    }

    /**
     * Detalhes principais de um filme
     *
     * @param titulo        titulo filme
     * @param realizador    nome do realizador
     * @param ano           lançamento
     * @param duracao       em minutos
     * @param idadeMinima   recomendada
     * @param classificacao indicada
     */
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
        int opcao = lerInteiro(sc);

        String nomeSala = "";
        String caminho = "";
        boolean salaValida = true;

        switch (opcao) {
            case 1:
                nomeSala = "Sala Mar";
                caminho = "GrandeEcra/Files/Sala_Mar.csv";
                break;
            case 2:
                nomeSala = "Sala Sol";
                caminho = "GrandeEcra/Files/Sala_Sol.csv";
                break;
            case 3:
                nomeSala = "Sala Terra";
                caminho = "GrandeEcra/Files/Sala_Terra.csv";
                break;
            default:
                System.out.println("Sala inválida.");
                salaValida = false;
                break;
        }

        if (salaValida) {
            String[][] matriz = ficheiroMatriz(caminho, ";");

            int ocupados = 0;
            int livres = 0;
            int totalLugares = 0;

            for (int i = 0; i < matriz.length; i++) {
                if (matriz[i] == null) {
                    continue;
                }
                for (int j = 0; j < matriz[i].length; j++) {
                    String valor = matriz[i][j];
                    if (valor.equals("0")) {
                        livres++;
                        totalLugares++;
                    } else if (valor.equals("1")) {
                        ocupados++;
                        totalLugares++;
                    }
                }
            }

            imprimirMapaSala(nomeSala, matriz);

            double taxaOcupado = 0.0;
            if (totalLugares > 0) {
                taxaOcupado = (ocupados * 100.0) / totalLugares;
            }

            System.out.println("\nO - Disponível | X - Ocupado");
            System.out.println("Lotação: " + totalLugares + " | Disponiveis: " + livres + " | Ocupados: " + ocupados);
            System.out.println("Taxa de ocupação: " + taxaOcupado + "%");
        }

        sc.nextLine();
        enter();
    }

    public static void reservarBilhetes() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n--- RESERVAR BILHETES ---");
        System.out.println("1. Sala Mar");
        System.out.println("2. Sala Sol");
        System.out.println("3. Sala Terra");
        System.out.print("Escolha a sala: ");
        int opcao = lerInteiro(sc);

        String nomeSala = "";
        String caminho = "";
        boolean salaValida = true;

        switch (opcao) {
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
                System.out.println("Sala invalida.");
                salaValida = false;
                break;
        }

        if (salaValida) {
            String[][] matriz = ficheiroMatriz(caminho, ";");
            String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};
            int livres = 0;

            System.out.println("\nSala: " + nomeSala);
            System.out.println("ECRA");
            System.out.println("================");

            for (int i = 0; i < matriz.length; i++) {
                if (matriz[i] != null) {
                    for (int j = 0; j < matriz[i].length; j++) {
                        if (!matriz[i][j].equals("1")) {
                            livres++;
                        }
                    }
                }
            }

            imprimirMapaSala(nomeSala, matriz);

            if (livres == 0) {
                System.out.println("A sala esta cheia. A regressar ao menu.");
            } else {
                int qtd = 0;
                while (qtd <= 0 || qtd > livres) {
                    System.out.print("Quantidade de bilhetes: ");
                    qtd = lerInteiro(sc);
                    if (qtd <= 0 || qtd > livres) {
                        System.out.println("Quantidade invalida. Lugares disponiveis: " + livres);
                    }
                }

                String[] reservados = new String[qtd];
                int guardados = 0;

                for (int b = 0; b < qtd; b++) {
                    boolean valido = false;

                    while (valido == false) {
                        System.out.println("\nO - Disponível | X - Ocupado");
                        System.out.print("Fila (letra): ");
                        String filaLetra = sc.next();
                        System.out.print("Lugar (numero): ");
                        int numeroLugar = lerInteiro(sc);

                        int f = indiceFila(filaLetra);
                        int n = numeroLugar - 1;

                        if (f < 0 || f >= matriz.length || matriz[f] == null || n < 0 || n >= matriz[f].length) {
                            System.out.println("Lugar indisponivel. Escolha outro lugar.");
                        } else {
                            String codigoLugar = letras[f] + numeroLugar;
                            boolean jaEscolhido = false;

                            for (int r = 0; r < guardados; r++) {
                                if (reservados[r].equalsIgnoreCase(codigoLugar)) {
                                    jaEscolhido = true;
                                }
                            }

                            if (matriz[f][n].equals("1") || jaEscolhido) {
                                System.out.println("Lugar indisponivel. Escolha outro lugar.");
                            } else {
                                matriz[f][n] = "1";
                                reservados[guardados] = codigoLugar;
                                guardados++;
                                valido = true;
                                System.out.println("Lugar selecionado.");
                            }
                        }
                    }
                }

                // atualiza ficheiro
                guardarMatrizSala(caminho, matriz);

                System.out.println("\n***** RESERVA CONCLUIDA *****");
                System.out.print("Sala " + nomeSala + " | Lugares: ");
                for (int a = 0; a < reservados.length; a++) {
                    System.out.print(reservados[a]);
                    if (a < reservados.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println(" | Total: " + qtd);
            }
        }
        sc.nextLine();
        enter();
    }

    /**
     * Filmes elegíveis segundo idade, critérios e apresenta os 3 com maior pontuação
     *
     * @throws FileNotFoundException
     */
    public static void recomendarFilmes() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        String caminho = "GrandeEcra/Files/GrandeEcra_Filmes.csv";
        File file = new File(caminho);
        Scanner leitor = new Scanner(file);

        // Pede os dados de preferência do cliente
        System.out.print("Idade do cliente: ");
        int idadeCliente = lerInteiro(sc);
        sc.nextLine();
        System.out.print("Genero preferido: ");
        String generoPreferido = sc.nextLine();
        System.out.print("Tempo disponivel (minutos): ");
        int tempoDisponivel = lerInteiro(sc);
        System.out.print("Ano minimo de lancamento: ");
        int anoMinimo = lerInteiro(sc);

        int totalLinhas = contarLinhasFicheiro(caminho);

        if (totalLinhas <= 1) {
            System.out.println("Nao existem filmes disponiveis para recomendacao.");
        } else {
            // Guarda apenas os filmes elegíveis (no máximo o número de linhas do ficheiro)
            String[] titulos = new String[totalLinhas];
            String[] generos = new String[totalLinhas];
            int[] duracoes = new int[totalLinhas];
            double[] classificacoes = new double[totalLinhas];
            int[] pontos = new int[totalLinhas];
            int qtdElegiveis = 0;

            // Salta o cabeçalho
            leitor.nextLine();

            while (leitor.hasNextLine()) {
                String linhaAtual = leitor.nextLine();
                String[] elementos = linhaAtual.split(";");

                if (elementos.length >= 8) {
                    String titulo = elementos[1];
                    String genero = elementos[2];
                    int ano = Integer.parseInt(elementos[4]);
                    int duracao = Integer.parseInt(elementos[5]);
                    int idadeMinima = Integer.parseInt(elementos[6]);
                    double classificacao = Double.parseDouble(elementos[7]);

                    // Exclui se a idade do cliente for inferior à idade mínima do filme
                    if (idadeCliente >= idadeMinima) {
                        int pontuacaoFilme = 0;

                        if (genero.equals(generoPreferido)) {
                            pontuacaoFilme += 30;
                        }
                        if (duracao <= tempoDisponivel) {
                            pontuacaoFilme += 20;
                        }
                        if (ano >= anoMinimo) {
                            pontuacaoFilme += 10;
                        }
                        if (classificacao >= 8.0) {
                            pontuacaoFilme += 20;
                        }
                        if (classificacao >= 9.0) {
                            pontuacaoFilme += 10;
                        }

                        titulos[qtdElegiveis] = titulo;
                        generos[qtdElegiveis] = genero;
                        duracoes[qtdElegiveis] = duracao;
                        classificacoes[qtdElegiveis] = classificacao;
                        pontos[qtdElegiveis] = pontuacaoFilme;
                        qtdElegiveis++;
                    }
                }
            }

            if (qtdElegiveis == 0) {
                System.out.println("Nao existem filmes elegiveis para os criterios indicados.");
            } else {
                // Ordena os filmes elegíveis: 1.º pontos, 2.º classificação, 3.º título (A-Z)
                for (int i = 0; i < qtdElegiveis - 1; i++) {
                    for (int j = i + 1; j < qtdElegiveis; j++) {
                        boolean trocar = false;

                        if (pontos[j] > pontos[i]) {
                            trocar = true;
                        } else if (pontos[j] == pontos[i]) {
                            if (classificacoes[j] > classificacoes[i]) {
                                trocar = true;
                            } else if (classificacoes[j] == classificacoes[i]) {
                                if (titulos[j].compareTo(titulos[i]) < 0) {
                                    trocar = true;
                                }
                            }
                        }

                        if (trocar) {
                            String tempTitulo = titulos[i];
                            titulos[i] = titulos[j];
                            titulos[j] = tempTitulo;

                            String tempGenero = generos[i];
                            generos[i] = generos[j];
                            generos[j] = tempGenero;

                            int tempDuracao = duracoes[i];
                            duracoes[i] = duracoes[j];
                            duracoes[j] = tempDuracao;

                            double tempClass = classificacoes[i];
                            classificacoes[i] = classificacoes[j];
                            classificacoes[j] = tempClass;

                            int tempPontos = pontos[i];
                            pontos[i] = pontos[j];
                            pontos[j] = tempPontos;
                        }
                    }
                }

                int limite = 3;
                if (qtdElegiveis < 3) {
                    limite = qtdElegiveis;
                }

                System.out.println("\n--- TOP RECOMENDACOES ---");
                for (int i = 0; i < limite; i++) {
                    System.out.println((i + 1) + ". " + titulos[i]
                            + " | Genero: " + generos[i]
                            + " | Duracao: " + duracoes[i] + " min"
                            + " | Classificacao: " + classificacoes[i]
                            + " | Pontos: " + pontos[i]);
                }
            }
        }
        leitor.close();
        sc.nextLine();
        enter();
    }

    public static void quiz() {

    }
}