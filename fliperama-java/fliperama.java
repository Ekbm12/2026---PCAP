/*
 * Disciplina: 2026--PCAP
 * Projeto   : MeuApp v5.0 - o Fliperama em Java (aula 33)
 * Autor     : João Vitor Monteiro
 * LIAC      : Menu com validacao e cadastro de jogadores em fichas (classe
 *             Jogador) numa lista que cresce, e um jogo que conta as
 *             partidas de quem jogou.
 */
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class jogador {
    String apelido;
    int partidas;
}

public class fliperama {
    static final String DONO = "João";
    static final String ARQUIVO = "jogadores.csv";
    static Scanner teclado = new Scanner(System.in);
    static Random sorteio = new Random();

    static void linha() {
        System.out.println("=========================================");
    }

    static void titulo(String texto) {
        linha();
        System.out.println("    " + texto);
        linha();
    }

    static int lerInteiro() {
        int numero = -1;

        if (teclado.hasNextInt()) {
            numero = teclado.nextInt();
        }
        teclado.nextLine();
        return numero;
    }

    static int lerNumero(String mensagem,int minimo, int maximo) {
        int numero;

        System.out.print(mensagem + ": ");
        numero = lerInteiro();
        while (numero < minimo || numero > maximo) {
            System.out.print("Opcao invalida! Tente de novo: ");
            numero = lerInteiro();
        }
        return numero;

    }

    static String lertexto(String mensagem) {
        System.out.print(mensagem + ": ");
        return teclado.nextLine();
    }

    static int buscar(ArrayList<jogador> jogadores, String procurado) {
        int i, qtd = jogadores.size();

        for (i = 0; i < qtd; i++) {
            if (jogadores.get(i).apelido == procurado) {
                return i;
            }
        }
        return -1;
    }
    static void salvar(ArrayList<jogador> jogadores) throws IOException {
        PrintWriter arquivo = new PrintWriter(ARQUIVO);
        jogador j;
        int i, qtd = jogadores.size();

        for (i = 0; i < qtd; i++) {
            j = jogadores.get(i);
            arquivo.println(j.apeido + "," + j.partidas);
        }
        arquivo.close();
    }

    static void carregar(ArrayList<jogador> jogadores) {
        File arquivo = new File(ARQUIVO);
        Scanner leitor;
        String[] partes;
        jogador j;

        if (!arquivo.exists ()) {
            return;
        }
        leitor = new Scanner(arquivo);
        while (leitor.hasNextLine()) {
            partes = leitor.nextLine().split(",");
            j = new jogador();
            j.apelido = partes[0];
            j.partidas = Integer.parseInt(partes [1]);
            jogadores.add(j);
        }
        leitor.close();
    }

    static void cadastrar(ArrayList<jogador> jogadores) {
        jogador novo = new jogador();

        titulo("NOVO JOGADOR");
        novo.apelido = lertexto("Apelido");
        novo.partidas = 0;
        jogadores.add(novo);
        System.out.println("jogador " + novo.apelido + " cadastrado.");
    }

    static void listar(ArrayList<jogador> jogadores) {
        jogador j;
        int i, qtd = jogadores.size();

        titulo("JOGADORES CADASTRO");
        if (qtd == 0) {
            System.out.println("Nenhum jogador cadastro ainda.");
        }
        for (i = 0; i < qtd; i++) {
            j = jogadores.get(i);
            System.out.println(j.apelido + " | " + j.partidas + " partidas");
        }
    }

    static void jogadorAdivinhe(ArrayList<jogador> jogadores) throws IOException {
        jogador jogador;
        String quem;
        int pos, segredo, palpite, tentativas;
    
        titulo("ADIVINHE O NUMERO");
        quem = lertexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Cadastre esse apelido antes de jogar");
            return;
        }

        segredo = sorteio.nextInt(100) + 1;
        System.out.println("Pensei num numero de 1 a 100.");

        palpite = lerNumero("Seu palpite", 1, 100);
        tentativas = 1;
        while (palpite != segredo) {
            if (palpite < segredo) {
                System.out.println("Maior!");
            } else {
                System.out.println("Menor");
            }
            palpite = lerNumero("Se palpite", 1, 100);
            tentativas = tentativas + 1; 
        }
        System.out.println("Acertou em " + tentativas + " tentativas, " + quem + "!");

        jogador = jogadores.get(pos);
        jogador.partidas = jogador.partidas + 1;
    }

    static String sortearjogada() {
        int n = sorteio.nextInt(3);

        if (n == 0) {
            return "pedra";
        } else if (n == 1) {
            return "papel";
        }
        return "tesoura";
    }

    static boolean vence(String a, String b) {
        return (a.equals("pedra") && b.equals("tesoura"))
        || (a.equals("papel") && b.equals("pedra"))
        || (a.equals("tesoura") && b.equals("papel"));
    }
    
    static String lerJogada(){
        String jogada = lertexto("Pedra, papel ou tesoura");

        while (!jogada.equals("pedra") && !jogada.equals("papel") && !jogada.equals("tesoura")) {
            jogada = lertexto("Jogada Invalida! pedra, papel ou tesoura");
        }
        return jogada;
    }

    static void jogarPedraPapel(ArrayList<jogador> jogadores) {
        jogador jogador;
        String quem, sua, minha;
        int pos;

        titulo("PEDRA, PAPEL E TESOURA");
        quem = lertexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1) {
            System.out.println("Cadastre esse apelido antes de jogar.");
            return;
        }
    
    sua = lerJogada();
    minha = sortearjogada();
    System.out.println("Eu joguei " + minha + ".");
    if (sua.equals(minha)) {
        System.out.println("Empate!");
    } else if (vence(sua, minha)) {
        System.out.println("Voce venceu, " + quem + "!");
    } else {
        System.out.println("Eu venci!");
    }

    jogador = jogadores.get(pos);
    jogador.partidas = jogador.partidas + 1;
}

    static void mostrarMenu() {
        linha();
        System.out.println(" FLIPERAMA DO " + DONO);
        linha();
        System.out.println("[1] Adivinhe o Numero");
        System.out.println("[2] Cadastrar jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[4] Pedra,Papel e tesoura");
        System.out.println("[0] Sair");
        linha();
    }
    
    
    public static void main(String [] args) throws IOException {
        ArrayList<jogador> jogadores = new ArrayList<jogador>();
        int opcao;

        carregar(jogadores);
        mostrarMenu();
        opcao = lerNumero("Sua Escolha", 0, 4);
        while (opcao != 0) {
            if (opcao == 1) {
                jogadorAdivinhe(jogadores);
            } else if (opcao == 2) {
                cadastrar(jogadores);
            } else if (opcao == 3) {
                listar((jogadores));
            } else {
                jogarPedraPapel(jogadores);
            }
            mostrarMenu();
            opcao =lerNumero("Sua escolha", 0, 4);
        }
        
        salvar(jogadores);
        titulo("Ate a proxima!");
    }

