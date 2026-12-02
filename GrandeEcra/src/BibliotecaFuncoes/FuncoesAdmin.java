package BibliotecaFuncoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesBasicas.*;

public class FuncoesAdmin {

    /**
     * Valida o username e a password introduzidos
     *
     * @param input Scanner ligado à entrada do utilizador.
     * @return {@code true} se as credenciais forem válidas {@code false} caso contrário.
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static boolean validarLoginAdmin(Scanner input) throws FileNotFoundException {
        String caminho = "GrandeEcra/Files/GrandeEcra_AdminLogin.csv";
        System.out.print("Username: ");
        String user = input.next();

        System.out.print("Password: ");
        String pass = input.next();

        Scanner leitor = new Scanner(new File(caminho));
        boolean autenticado = false;

        while (leitor.hasNextLine()) {
            String linha = leitor.nextLine();
            String[] partes = linha.split(";");
            if (partes.length >= 2) { // duas colunas
                if (partes[0].equals(user) && partes[1].equals(pass)) {
                    autenticado = true;
                }
            }
        }

        leitor.close();
        return autenticado;
    }

    /**
     * Apresenta um submenu com os 9 ficheiros.
     *
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void consultarFicheiros() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);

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
        System.out.print("\nIntroduza o número da opção que deseja: ");

        int subMenu = lerInteiro(sc);
        String caminho = "";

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
                System.out.println("\nVoltar...\n");
                break;
            default:
                System.out.println("\nOpção inválida: " + subMenu + "\n");
                break;
        }

        if (caminho.equals("") == false) {
            System.out.println("\n*** CONTEÚDO DO FICHEIRO ***");
            imprimirFicheiro(caminho);
        }
        enter();
    }

    /**
     * Calcula e apresenta o total de bilhetes vendidos, receita total e  valor médio.
     *
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void estatVendas() throws FileNotFoundException {
        String caminho = "GrandeEcra/Files/GrandeEcra_Bilhetes.csv";
        int totalVendido = contarLinhasFicheiro(caminho) - 1;

        if (totalVendido <= 0) {
            System.out.println("Total de bilhetes vendidos: 0");
            System.out.println("Receita total: 0.00 €");
            System.out.println("Valor médio por bilhete: 0.00 €");
        } else {
            File file = new File(caminho);
            Scanner leitor = new Scanner(file);
            double receitaTotal = 0.0;

            if (leitor.hasNextLine()) {
                leitor.nextLine();
            }
            while (leitor.hasNextLine()) {
                String linhaAtual = leitor.nextLine();
                String[] elementosLinha = linhaAtual.split(";");

                if (elementosLinha.length >= 11) {
                    receitaTotal += Double.parseDouble(elementosLinha[10]);
                }
            }
            leitor.close();

            double valorMedio = receitaTotal / totalVendido;

            System.out.println("Total de bilhetes vendidos: " + totalVendido);
            System.out.println("Receita total: " + receitaTotal + " €");
            System.out.println("Valor médio por bilhete: " + valorMedio + " €");
        }

        enter();
    }

    /**
     * Apresenta a quantidade de bilhetes vendidos e a receita total por sala.
     *
     * @throws FileNotFoundException Caso o ficheiro de bilhetes não seja encontrado.
     */
    public static void receitaSala() throws FileNotFoundException {
        String caminho = "GrandeEcra/Files/GrandeEcra_Bilhetes.csv";
        File file = new File(caminho);
        Scanner sc = new Scanner(file);

        int totalLinhas = contarLinhasFicheiro(caminho);
        int bilhetesMar = 0;
        double receitaMar = 0.0;

        int bilhetesSol = 0;
        double receitaSol = 0.0;

        int bilhetesTerra = 0;
        double receitaTerra = 0.0;

        if (totalLinhas <= 1) {
            System.out.println("Sala Mar: 0.00 €");
            System.out.println("Sala Sol: 0.00 €");
            System.out.println("Sala Terra: 0.00 €");
        } else {
            sc.nextLine();

            while (sc.hasNextLine()) {
                String linhaAtual = sc.nextLine();
                String[] elementos = linhaAtual.split(";");

                if (elementos.length >= 11) {
                    String sala = elementos[6];
                    double valor = Double.parseDouble(elementos[10]);

                    if (sala.equals("Mar")) {
                        receitaMar += valor;
                        bilhetesMar++;
                    } else if (sala.equals("Sol")) {
                        receitaSol += valor;
                        bilhetesSol++;
                    } else if (sala.equals("Terra")) {
                        receitaTerra += valor;
                        bilhetesTerra++;
                    }
                }
            }
            System.out.println("**** RECEITA POR SALA ****");
            System.out.println("Sala Mar: " + receitaMar + " € (" + bilhetesMar + " bilhetes)");
            System.out.println("Sala Sol: " + receitaSol + " € (" + bilhetesSol + " bilhetes)");
            System.out.println("Sala Terra: " + receitaTerra + " € (" + bilhetesTerra + " bilhetes)");
        }

        sc.close();
        enter();
    }

    /**
     * Pede o título do filme e apresenta os bilhetes vendidos e a receita.
     *
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void receitaFilme() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        String caminho = "GrandeEcra/Files/GrandeEcra_Bilhetes.csv";
        File file = new File(caminho);
        Scanner leitor = new Scanner(file);

        System.out.print("\nDigite o título do filme: ");
        String tituloProcurado = sc.nextLine();

        int totalLinhas = contarLinhasFicheiro(caminho);
        int quantBilhetes = 0;
        double receitaTotal = 0.0;

        if (totalLinhas <= 1) {
            System.out.println("Não exitem vendas para o filme: " + tituloProcurado);
        } else {
            if (leitor.hasNextLine()) {
                leitor.nextLine();
            }

            while (leitor.hasNextLine()) {
                String linhaAtual = leitor.nextLine();
                String[] elementos = linhaAtual.split(";");

                if (elementos.length >= 11) {
                    String filmeLinha = elementos[5];
                    if (filmeLinha.equalsIgnoreCase(tituloProcurado)) {
                        try {
                            double valor = Double.parseDouble(elementos[10]);
                            quantBilhetes++;
                            receitaTotal += valor;
                        } catch (NumberFormatException e) {
                        }
                    }
                }
            }

            if (quantBilhetes == 0) {
                System.out.println("Não exitem vendas para o filme: " + tituloProcurado);
            } else {
                System.out.println("Filme: " + tituloProcurado);
                System.out.println("Quantidade de bilhetes vendidos: " + quantBilhetes);
                System.out.println("Receita total: " + receitaTotal + "€");
            }
        }

        leitor.close();
        enter();
    }

    /**
     * Apresenta os 3 filmes com maior receita
     *
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void topTresfilmesMaiorReceita() throws FileNotFoundException {
        String caminho = "GrandeEcra/Files/GrandeEcra_Bilhetes.csv";
        int totalLinhas = contarLinhasFicheiro(caminho);

        if (totalLinhas <= 1) {
            System.out.println("Nao existem bilhetes vendidos no histórico.");
        } else {
            String[] filmes = new String[totalLinhas];//dados filme
            int[] bilhetes = new int[totalLinhas];
            double[] receitas = new double[totalLinhas];
            int totalFilmesUnicos = 0;

            File file = new File(caminho);
            Scanner leitor = new Scanner(file);

            if (leitor.hasNextLine()) {
                leitor.nextLine();

                while (leitor.hasNextLine()) {
                    String linha = leitor.nextLine();
                    String[] elementos = linha.split(";");

                    if (elementos.length >= 11) {
                        String titulo = elementos[5];
                        double valor = Double.parseDouble(elementos[10]);

                        int indiceEncontrado = -1;
                        for (int i = 0; i < totalFilmesUnicos; i++) {
                            if (filmes[i].equals(titulo)) {
                                indiceEncontrado = i;
                            }
                        }

                        if (indiceEncontrado != -1) {
                            bilhetes[indiceEncontrado]++;
                            receitas[indiceEncontrado] += valor;
                        } else {
                            filmes[totalFilmesUnicos] = titulo;
                            bilhetes[totalFilmesUnicos] = 1;
                            receitas[totalFilmesUnicos] = valor;
                            totalFilmesUnicos++;
                        }
                    }
                }
                leitor.close();

                for (int i = 0; i < totalFilmesUnicos - 1; i++) {
                    for (int j = i + 1; j < totalFilmesUnicos; j++) {
                        boolean trocar = false;

                        if (receitas[j] > receitas[i]) {
                            trocar = true;
                        } else if (receitas[j] == receitas[i]) {
                            if (filmes[j].compareTo(filmes[i]) < 0) {
                                trocar = true;
                            }
                        }

                        if (trocar) {
                            String tempF = filmes[i];
                            filmes[i] = filmes[j];
                            filmes[j] = tempF;

                            int tempB = bilhetes[i];
                            bilhetes[i] = bilhetes[j];
                            bilhetes[j] = tempB;

                            double tempR = receitas[i];
                            receitas[i] = receitas[j];
                            receitas[j] = tempR;
                        }
                    }
                }

                int limite = 3;
                if (totalFilmesUnicos < 3) {
                    limite = totalFilmesUnicos;
                }

                System.out.println("\nTOP 3 FILMES COM MAIOR RECEITA");
                for (int i = 0; i < limite; i++) {
                    System.out.println((i + 1) + ". " + filmes[i] + " | " + bilhetes[i] + " bilhetes | " + receitas[i] + " €");
                }
            }
            enter();
        }
    }

    /**
     * Repõe todos os lugares da sala escolhida para 0
     *
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void resetarSala() throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);

        System.out.println("1 - Mar | 2 - Terra | 3 - Sol");
        System.out.print("Introduza o número da sala para resetar: ");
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
                nomeSala = "Terra";
                caminho = "GrandeEcra/Files/Sala_Terra.csv";
                break;
            case 3:
                nomeSala = "Sol";
                caminho = "GrandeEcra/Files/Sala_Sol.csv";
                break;
            default:
                System.out.println("Sala invalida.");
                salaValida = false;
                break;
        }

        if (salaValida == true) {
            System.out.print("Confirma a reposição da lotação? (S/N): ");
            String confirmacao = sc.next();

            if (confirmacao.equalsIgnoreCase("S")) {
                String[][] matriz = ficheiroMatriz(caminho, ";");
                int lugaresLibertados = 0;
                int totalLugares = 0;

                for (int i = 0; i < matriz.length; i++) {
                    if (matriz[i] != null) {
                        for (int j = 0; j < matriz[i].length; j++) {
                            totalLugares++;
                            if (matriz[i][j].equals("1")) {
                                lugaresLibertados++;
                            }
                            matriz[i][j] = "0";//disponivel
                        }
                    }
                }
                guardarMatrizSala(caminho, matriz);

                System.out.println(lugaresLibertados + " lugares libertados.");
                System.out.println("Sala " + nomeSala + ": " + totalLugares + " lugares disponíveis de " + totalLugares + ".");
            } else {
                System.out.println("Operação cancelada. O ficheiro não foi alterado.");
            }
        }
        enter();
    }

    /**
     * Imprime o ficheiro de Copyright
     *
     * @throws FileNotFoundException Caso o ficheiro não seja encontrado.
     */
    public static void sair() throws FileNotFoundException {
        String caminho = "GrandeEcra/Files/GrandeEcra_Copyright.txt";
        imprimirFicheiro(caminho);
    }
}

