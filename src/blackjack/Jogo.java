package blackjack;

import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Jogo {
    
    private JFrame janelaBlackJack;
    private JLabel player1Txt, player2Txt;
    
    public void iniciarJogo() {
        
        criaJanela();

        //criar deck do jogo
        Deck deckjogo = new Deck();
        deckjogo.criarDeckInteiro();
        deckjogo.embaralhar();
        //criar deck para o jogador
        Deck deckjogador = new Deck();
        Deck deckDealer = new Deck();

      double dinheiroJOG = 100.00;

        Scanner scanner = new Scanner(System.in);

        //Loop dos turnos do jogo(acontece ate alguem falir)
        while (dinheiroJOG>0){
        //QUE COMECE OS JOGOS
        //APOSTAS DO JOGADOR
            System.out.println("Voce tem R$ "+dinheiroJOG+", quanto deseja apostar?");
            double apostaJOG = scanner.nextDouble();
            if (dinheiroJOG< apostaJOG){
                System.out.println("Voce foi abobado e apostou mais do que tinha.");
                break;
            }
            boolean acabaRodada = false;

            //pegar cartas JOGADOR (duas vezes pq sao duas cartas)
            deckjogador.pegarCarta(deckjogo);
            deckjogador.pegarCarta(deckjogo);
            //pegar cartas DEALER (duas vezes pq sao duas cartas)
            deckDealer.pegarCarta(deckjogo);
            deckDealer.pegarCarta(deckjogo);

            while (true){
                System.out.println("SEU DECK:");
                System.out.println(deckjogador.toString());
                System.out.println("O deu deck esta com o valor de: "+ deckjogador.valorDasCartas());

                //MAO DO DEALER
                System.out.println("Mão do dealer: "+ deckDealer.getCarta(0).toString()+ "[SEGREDO]");

                //O que o jogarod quer fazer
                System.out.println("Quer outra carta (1) " +
                                   "Passa vez (2)");
                int resposta = scanner.nextInt();

                //Mais uma carta
                if(resposta ==1){
                    deckjogador.pegarCarta(deckjogo);
                    System.out.println("voce pegou um "+ deckjogador.getCarta(deckjogador.tamanhoDeck()-1));
                    if (deckjogador.valorDasCartas()> 21){
                        System.out.println("Se fufu, seu deck passou de 21 -> "+deckjogador.valorDasCartas() );
                        dinheiroJOG -= apostaJOG;
                        acabaRodada = true;
                        break;
                    }
                }
                if (resposta == 2){
                    break;
                }

            }
            System.out.println("Deck do dealer: "+ deckDealer.toString());
            //ve se o dealer tem deck maior que o do jogador
            if (deckDealer.valorDasCartas()>deckjogador.valorDasCartas() &&acabaRodada == false){
                System.out.println("O dealer bateu na sua cara e te chamou de bobo(ele ganhou)");
                dinheiroJOG-=apostaJOG;
                acabaRodada=true;
            }
            //dealer fica pegando cartas ate 16, com 17 ele so passa a vez
            while (deckDealer.valorDasCartas()<17 && acabaRodada == false){
                deckDealer.pegarCarta(deckjogo);
                System.out.println("Delaer pegou: "+ deckDealer.getCarta(deckDealer.tamanhoDeck()-1).toString());
            }
            System.out.println("Mao do dealer tem valor de: "+deckDealer.valorDasCartas());
            //ve se o dealer perdeu
            if (deckDealer.valorDasCartas()>21&& acabaRodada ==false){
                System.out.println("Dealer tomou na jabiraca! Voce venceu");
                dinheiroJOG +=apostaJOG;
                acabaRodada = true;
            }
            if (deckjogador.valorDasCartas()== deckDealer.valorDasCartas()&&acabaRodada==false){
                System.out.println("Empatou");
                acabaRodada=true;
            }
            if (deckjogador.valorDasCartas() > deckDealer.valorDasCartas()&& acabaRodada == false){
                System.out.println("VOCE GANHO!!!!!É DO BRASIL");
            }

            //mandar todas as cartas para o deck do JOGO
            deckjogador.moverTudoParaDeck(deckjogo);
            deckDealer.moverTudoParaDeck(deckjogo);
            System.out.println("fim da rodada");
        }

        System.out.println("O JOGO ACABOU, O BOBAO FALIU");
    }
    
    public void criaJanela(){
        //definindo a janela principal do jogo
        this.janelaBlackJack = new JFrame("Blackjack / 21");
        this.janelaBlackJack.setVisible(true);
        this.janelaBlackJack.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.janelaBlackJack.setSize(800, 600);
        this.janelaBlackJack.setLayout(null);
        
        //definindo players
        this.player1Txt = new JLabel("Jogador 1");
        this.player1Txt.setSize(60, 40);
        this.player1Txt.setLocation(150, 100);//x, y
        this.janelaBlackJack.add(player1Txt);
        
        this.player2Txt = new JLabel("Jogador 2");
        this.player2Txt.setSize(60, 40);
        this.player2Txt.setLocation(550, 100);//x, y
        this.janelaBlackJack.add(player2Txt);
        
        
    }

}
