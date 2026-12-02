package BibliotecaFuncoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesBasicas.*;

public class FuncoesCliente {

    /**
     * Novo registro de um cliente.
     */
    public static void novoRegistro() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nNOVO REGISTRO - GRANDE ECRÃ");
        System.out.print(">Nome: ");
        String nome = sc.nextLine();

        System.out.print(">Contacto: ");
        String contacto = sc.nextLine();

        System.out.print(">Email: ");
        String email = sc.nextLine();

        System.out.println("\nCliente inserido com sucesso! ;)");
        System.out.println("Nome: " + nome);
        System.out.println("Contacto: " + contacto);
        System.out.println("Email: " + email);

        enter();
    }

    /**
     * Imprime o cartaz.
     *
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void consultarCartaz() throws FileNotFoundException {
        String caminho = ("GrandeEcra/Files/GrandeEcra_Cartaz.txt");
        System.out.println("\n****** FILMES EM CARTAZ ******");
        imprimirFicheiro(caminho);

        enter();
    }

    /**
     * Detalhes de um filme.
     *
     * @param titulo        título filme
     * @param realizador    nome do realizador
     * @param ano           lançamento
     * @param duracao       em minutos
     * @param idadeMinima   recomendada
     * @param classificacao indicada
     */
    public static void apresentarFilme(String titulo, String realizador, String ano, String duracao, String idadeMinima, String classificacao) {
        System.out.println("- " + titulo + " | " + realizador + " | " + ano + " | " + duracao + " min | " + idadeMinima + "+ | " + classificacao);
    }

    public static void mapaSala() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nESCOLHA QUAL MAPA DESEJA VISUALIZAR");
        System.out.println("1. Sala Mar");
        System.out.println("2. Sala Sol");
        System.out.println("3. Sala Terra");
        System.out.print("\nDigite o número da sala: ");
        int opcao = lerInteiro(sc);

        String nomeSala = "";
        String caminho = "";
        boolean salaValida = true;

        switch (opcao) {
            case 1:
                nomeSala = "SALA MAR";
                caminho = "GrandeEcra/Files/Sala_Mar.csv";
                break;
            case 2:
                nomeSala = "SALA SOL";
                caminho = "GrandeEcra/Files/Sala_Sol.csv";
                break;
            case 3:
                nomeSala = "SALA TERRA";
                caminho = "GrandeEcra/Files/Sala_Terra.csv";
                break;
            default:
                System.out.println("Sala inválida.");
                salaValida = false;
                break;
        }

        if (salaValida) {
            String[][] matriz = ficheiroMatriz(caminho, ";");

            int livres = 0;
            int ocupados = 0;
            int totalLugares = 0;

            //contar lugares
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

            imprimirMapaSala(nomeSala, matriz);//visualizar sala

            double taxaOcupado = 0.0;
            if (totalLugares > 0) {
                taxaOcupado = (ocupados * 100.0) / totalLugares;
            }

            System.out.println("\nO - Disponível | X - Ocupado");
            System.out.println("Lotação: " + totalLugares + " | Disponíveis: " + livres + " | Ocupados: " + ocupados);
            System.out.println("Taxa de ocupação: " + taxaOcupado + "%");
        }

        enter();
    }

    /**
     * Reserva de um ou vários lugares em uma sala.
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void reservarBilhetes() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n--- RESERVAR BILHETES ---");
        System.out.println("1. Sala Mar");
        System.out.println("2. Sala Sol");
        System.out.println("3. Sala Terra");
        System.out.print("Digite o número da sala: ");
        int opcao = FuncoesBasicas.lerInteiro(sc);

        String nomeSala = "";
        String caminho = "";
        boolean salaValida = true;

        // Define o nome e o caminho do ficheiro CSV conforme a sala escolhida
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
                System.out.println("Sala inválida.");
                salaValida = false;
                break;
        }

        if (salaValida) {
            String[][] matriz = FuncoesBasicas.ficheiroMatriz(caminho, ";");
            String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L"};

            int livres = 0;

            // lugares livres na matriz da sala
            for (int i = 0; i < matriz.length; i++) {
                if (matriz[i] != null) {
                    for (int j = 0; j < matriz[i].length; j++) {
                        if (!matriz[i][j].trim().equals("1")) {
                            livres++;
                        }
                    }
                }
            }

            imprimirMapaSala(nomeSala, matriz);

            if (livres == 0) {
                System.out.println("A sala está cheia. A regressar ao menu...");
            } else {
                int quantidade = 0;


                while (quantidade <= 0 || quantidade > livres) {
                    System.out.print("Quantidade de bilhetes: ");
                    quantidade = FuncoesBasicas.lerInteiro(sc);
                    if (quantidade <= 0 || quantidade > livres) {
                        System.out.println("Quantidade inválida. Lugares disponíveis: " + livres);
                    }
                }

                String[] reservados = new String[quantidade];
                int guardados = 0;

                // repete para cada bilhete
                for (int b = 0; b < quantidade; b++) {
                    boolean valido = false;

                    // Repete a seleção deste bilhete até o utilizador escolher um lugar válido e livre
                    while (valido==false) {
                        System.out.println("\nO - Disponível | X - Ocupado");
                        System.out.print("Fila (letra): ");
                        String filaLetra = sc.next().trim();

                        System.out.print("Lugar (número): ");
                        int numeroLugar = lerInteiro(sc);

                        int f = indiceFila(filaLetra);
                        int n = numeroLugar - 1;

                        // se tudo existe no limite da matriz
                        if (f < 0 || f >= matriz.length || matriz[f] == null || n < 0 || n >= matriz[f].length) {
                            System.out.println("Lugar inválido ou fora da sala. Escolha outro lugar.");
                        } else {
                            String codigoLugar = letras[f] + numeroLugar;
                            boolean jaEscolhido = false;

                            // verifica se o lugar foi escolhido na reserva
                            for (int r = 0; r < guardados; r++) {
                                if (reservados[r].equalsIgnoreCase(codigoLugar)) {
                                    jaEscolhido = true;
                                }
                            }

                            // Verifica se já está ocupado no CSV ("1") ou já foi escolhido agora
                            if (matriz[f][n].trim().equals("1") || jaEscolhido) {
                                System.out.println("Lugar indisponível. Escolha outro lugar.");
                            } else {
                                // Marca o lugar como ocupado ("1") na matriz
                                matriz[f][n] = "1";
                                reservados[guardados] = codigoLugar;
                                guardados++;
                                valido = true;
                                System.out.println("Lugar selecionado.");
                            }
                        }
                    }
                }

                FuncoesBasicas.guardarMatrizSala(caminho, matriz); //matriz atualizada

                System.out.println("\n***** RESERVA CONCLUÍDA *****");
                System.out.print("Sala " + nomeSala + " | Lugares: ");
                for (int a = 0; a < reservados.length; a++) {
                    System.out.print(reservados[a]);
                    if (a < reservados.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println(" | Total: " + quantidade);
            }
        }
        enter();
    }

    /**
     * Filmes selecionados por idade, critérios e apresenta os 3 com maior pontuação.
     *
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void recomendarFilmes() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        String caminho = "GrandeEcra/Files/GrandeEcra_Filmes.csv";
        File file = new File(caminho);
        Scanner leitor = new Scanner(file);

        // pede os dados
        System.out.print("Idade do cliente: ");
        int idadeCliente = lerInteiro(sc);

        System.out.print("Género preferido: ");
        String generoPreferido = sc.nextLine();

        System.out.print("Tempo disponível (minutos): ");
        int tempoDisponivel = lerInteiro(sc);

        System.out.print("Ano mínimo de lancamento: ");
        int anoMinimo = lerInteiro(sc);

        int totalLinhas = contarLinhasFicheiro(caminho);

        if (totalLinhas <= 1) {
            System.out.println("Nao existem filmes disponíveis.");
        } else {
            // armazena apenas os filmes elegíveis
            String[] titulos = new String[totalLinhas];
            String[] generos = new String[totalLinhas];
            int[] duracoes = new int[totalLinhas];
            double[] classificacoes = new double[totalLinhas];
            int[] pontos = new int[totalLinhas];
            int quantElegiveis = 0;

            if (leitor.hasNextLine()) {
                leitor.nextLine();
            }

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

                    // se a idade do cliente for inferior à idade mínima do filme, excluido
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

                        titulos[quantElegiveis] = titulo;
                        generos[quantElegiveis] = genero;
                        duracoes[quantElegiveis] = duracao;
                        classificacoes[quantElegiveis] = classificacao;
                        pontos[quantElegiveis] = pontuacaoFilme;
                        quantElegiveis++;
                    }
                }
            }

            if (quantElegiveis == 0) {
                System.out.println("Não existem filmes elegíveis para os critérios indicados.");
            } else {
                // ordem dos filmes elegíveis
                for (int i = 0; i < quantElegiveis - 1; i++) {
                    for (int j = i + 1; j < quantElegiveis; j++) {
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
                if (quantElegiveis < 3) {
                    limite = quantElegiveis;
                }

                System.out.println("\n*** TOP RECOMENDAÇÕES ***");
                for (int i = 0; i < limite; i++) {
                    System.out.println((i + 1) + ". " + titulos[i]
                            + " | Género: " + generos[i]
                            + " | Duração: " + duracoes[i] + " min"
                            + " | Classificação: " + classificacoes[i]
                            + " | Pontos: " + pontos[i]);
                }
            }
        }
        leitor.close();
        enter();
    }

    public static void quiz() throws FileNotFoundException{
        Scanner sc = new Scanner(System.in);
        String caminho = "GrandeEcra/Files/GrandeEcra_Quiz.csv";
        File file = new File(caminho);

        System.out.println("\n*** QUIZ CINEMATOGRÁFICO ***");
        System.out.println("1 - Curta-Metragem (5 questões)");
        System.out.println("2 - Longa-Metragem (10 questões)");
        System.out.println("3 - Saga Completa (20 questões)");
        System.out.print("\nEscolha o número da modalidade: ");

        int modalidade = lerInteiro(sc);

        switch (modalidade) {
            case 1:
                System.out.println("\nModalidade selecionada: Curta-Metragem (5 questões).");
                System.out.println("Esta funcionalidade encontra-se em construção.");
                break;
            case 2:
                System.out.println("\nModalidade selecionada: Longa-Metragem (10 questões).");
                System.out.println("Esta funcionalidade encontra-se em construção.");
                break;
            case 3:
                System.out.println("\nModalidade selecionada: Saga Completa (20 questões).");
                System.out.println("Esta funcionalidade encontra-se em construção.");
                break;
            default:
                System.out.println("Modalidade inválida.");
                break;
        }
        enter();
    }
}