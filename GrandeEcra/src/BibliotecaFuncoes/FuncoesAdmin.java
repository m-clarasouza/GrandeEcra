package BibliotecaFuncoes;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static BibliotecaFuncoes.FuncoesBasicas.*;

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
    public static void estatVendas() throws FileNotFoundException {
        File file = new File("GrandeEcra/Files/GrandeEcra_Bilhetes.csv");
        Scanner sc = new Scanner(file);
        int totalVendido = 0;
        double receitaTotal = 0;
        double valorMedio = 0;

        totalVendido = contarLinhasFicheiro("GrandeEcra/Files/GrandeEcra_Bilhetes.csv") - 1;

        if (totalVendido <= 0) {
            System.out.println("Total de bilhetes vendidos: 0");
            System.out.println("Receita total: 0.00 €");
            System.out.println("Valor medio por bilhete: 0.00 €");
        } else {
            System.out.println("Total bilhetes: " + totalVendido);
            sc.nextLine();

            while (sc.hasNextLine()) {
                String linhaAtual = sc.nextLine();
                String[] elementosLinha = linhaAtual.split(";");

                receitaTotal += Double.parseDouble(elementosLinha[10]);
            }
            System.out.println("Receita total de bilhetes: " + receitaTotal + "€");

            valorMedio = receitaTotal / totalVendido;
            System.out.println("Valor médio por bilhete: " + valorMedio + "€");
        }

        sc.close();
    }
    public static void receitaSala() throws FileNotFoundException {
    String caminho = "GrandeEcra/Files/GrandeEcra_Bilhetes.csv";
    File file = new File(caminho);
    Scanner sc = new Scanner(file);

    int totalLinhas = contarLinhasFicheiro(caminho);
    //receita por sala
    int bilhetesMar = 0;
    int bilhetesSol = 0;
    int bilhetesTerra = 0;

    //bilhetes vendidos por sala
    double receitaMar = 0.0;
    double receitaSol = 0.0;
    double receitaTerra = 0.0;

    if (totalLinhas<=1){
        System.out.println("Sala Mar: 0.00 €");
        System.out.println("Sala Sol: 0.00 €");
        System.out.println("Sala Terra: 0.00 €");
    } else {
        sc.nextLine();//saltar cabeçalho

        while (sc.hasNextLine()){
            String linhaAtual = sc.nextLine();
            String [] elementos = linhaAtual.split(";");

            // indice 6 = nome da sala e indice 10 = valor do bilhete
            String sala = elementos[6];
            double valor = Double.parseDouble(elementos[10]);

            // somar e incrementar o contador conforme a sala
            if (sala.equals("Mar")){
                receitaMar += valor;
                bilhetesMar++;
            } else if (sala.equals("Sol")) {
                receitaSol +=valor;
                bilhetesSol++;
            } else if (sala.equals("Terra")) {
                receitaTerra += valor;
                bilhetesTerra++;
            }
        }
        System.out.println("--- RECEITA POR SALA ---");
        System.out.println("Sala Mar: " + receitaMar + " € (" + bilhetesMar + " bilhetes)");
        System.out.println("Sala Sol: " + receitaSol + " € (" + bilhetesSol + " bilhetes)");
        System.out.println("Sala Terra: " + receitaTerra + " € (" + bilhetesTerra + " bilhetes)");
    }
        sc.close();//fechar Scanner
    }
    public static void receitaFilme() throws  FileNotFoundException{
    Scanner sc = new Scanner(System.in);
    String caminho = "GrandeEcra/Files/GrandeEcra_Bilhetes.csv";
    File file = new File(caminho);
    Scanner leitor = new Scanner(file);

        System.out.println("Digite o titulo do filme: ");
        String tituloProcurado= sc.nextLine();

        int totalLinhas = contarLinhasFicheiro(caminho);
        int quantBilhetes = 0;
        double receitaTotal= 0.0;

        if (totalLinhas <=1 ){
            System.out.println("Não exitem vendas para o filme: " + tituloProcurado);
        }else {
            leitor.nextLine();

            while (leitor.hasNextLine()){
                String linhaAtual = leitor.nextLine();
                String[] elementos = linhaAtual.split(";");

                if (elementos.length >= 11){
                    String filmeLinha = elementos[5];
                    if (filmeLinha.equals(tituloProcurado)){
                        quantBilhetes++;
                        receitaTotal += Double.parseDouble(elementos[10]);
                    }
                }
            }

            if (quantBilhetes==0){
                System.out.println("Não exitem vendas para o filme: " + tituloProcurado);
            }else {
                System.out.println("Filme: " + tituloProcurado);
                System.out.println("Quantidade de bilhetes vendidos: " + quantBilhetes);
                System.out.println("Receita total: " + receitaTotal + "€");
            }
        }
        leitor.close();
    }

    public static void topTresfilmesMaiorReceita() {

    }

    public static void resetarSala() {

    }
}



