package blackjack;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

public class Jogo {
    
    private JFrame janelaBlackJack;
    private JLabel player1Txt, player2Txt;
    private JList<String> cartasP1, cartasP2;
      private DefaultListModel<String> modeloCartasP1;
    
    private double saldoJogador1 = 100.00, saldoJogador2 = 100.00;
    private boolean acabaRodada;
    private int vez = 0;
    private double apostaJOG;
    
    public void iniciarJogo() {
        
        criaJanela();
        
        
        
        //adiciona os botões para o jogador 1
        JButton pegaCartaBtn1 = new JButton("Pegar outra carta");
        pegaCartaBtn1.setSize(140, 40);
        pegaCartaBtn1.setLocation(105, 250);
        this.janelaBlackJack.add(pegaCartaBtn1);
                        
        JButton passaVezBtn1 = new JButton("Passar a vez");
        passaVezBtn1.setSize(140, 40);
        passaVezBtn1.setLocation(105, 350);
        this.janelaBlackJack.add(passaVezBtn1);
        
        //adiciona os botões para o jogador 2
        JButton pegaCartaBtn2 = new JButton("Pegar outra carta");
        pegaCartaBtn2.setSize(140, 40);
        pegaCartaBtn2.setLocation(510, 250);
        this.janelaBlackJack.add(pegaCartaBtn2);
                        
        JButton passaVezBtn2 = new JButton("Passar a vez");
        passaVezBtn2.setSize(140, 40);
        passaVezBtn2.setLocation(510, 350);
        this.janelaBlackJack.add(passaVezBtn2);
        

        //criar deck do jogo
        Deck deckjogo = new Deck();
        deckjogo.criarDeckInteiro();
        deckjogo.embaralhar();
        
        //criar deck para o jogador
        Deck deckJogador1 = new Deck();
        Deck deckJogador2 = new Deck();
        

        // Inicializar o modelo e JList para as cartas do jogador 1
        this.modeloCartasP1 = new DefaultListModel<>();
        this.cartasP1 = new JList<>(modeloCartasP1);
        JScrollPane scrollPaneP1 = new JScrollPane(cartasP1);
        scrollPaneP1.setSize(150, 120);
        scrollPaneP1.setLocation(50, 140);
        this.janelaBlackJack.add(scrollPaneP1);
        
        // JList para o jogador 2 (Dealer)
        DefaultListModel<String> modeloCartasP2 = new DefaultListModel<>();
        this.cartasP2 = new JList<>(modeloCartasP2);
        JScrollPane scrollPaneP2 = new JScrollPane(cartasP2);
        scrollPaneP2.setSize(150, 120);
        scrollPaneP2.setLocation(500, 140);
        this.janelaBlackJack.add(scrollPaneP2);

        // Método para atualizar a exibição das cartas do jogador 1
        Runnable atualizarCartasP1 = () -> {
            modeloCartasP1.clear();
            for (int i = 0; i < deckJogador1.tamanhoDeck(); i++) {
                Cartas carta = deckJogador1.getCarta(i);
                modeloCartasP1.addElement(carta.toString());
            }
            // Atualizar o valor total das cartas
            player1Txt.setText("Jogador 1 - Pontos: " + deckJogador1.valorDasCartas());
        };

        // Método para atualizar a exibição das cartas do dealer
        Runnable atualizarCartasP2 = () -> {
            modeloCartasP2.clear();
            for (int i = 0; i < deckJogador2.tamanhoDeck(); i++) {
                Cartas carta = deckJogador2.getCarta(i);
                modeloCartasP2.addElement(carta.toString());
            }
            player2Txt.setText("Dealer - Pontos: " + deckJogador2.valorDasCartas());
        };

        
        pegaCartaBtn1.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                //adiciona a carta de cima na mão do jogador
                if(Jogo.this.vez == 0){
                    deckJogador1.pegarCarta(deckjogo);
                    JOptionPane.showMessageDialog(null, "Você pegou um " + deckJogador1.getCarta(deckJogador1.tamanhoDeck()-1));

                    //analisa se ele passou de 21
                    if (deckJogador1.valorDasCartas()> 21){
                        System.out.println("Seu deck passou de 21 -> " + deckJogador1.valorDasCartas());
                        Jogo.this.saldoJogador1 -= Jogo.this.apostaJOG;
                        Jogo.this.acabaRodada = true;
                    }
                }
            }
        });
                
        passaVezBtn1.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                Jogo.this.vez = 1;
                JOptionPane.showMessageDialog(null, "Passou a vez");
            }
        });
        
        pegaCartaBtn2.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                //adiciona a carta de cima na mão do jogador
                if(Jogo.this.vez == 1){
                    deckJogador2.pegarCarta(deckjogo);
                    JOptionPane.showMessageDialog(null, "Você pegou um " + deckJogador2.getCarta(deckJogador2.tamanhoDeck()-1));

                    //analisa se ele passou de 21
                    if (deckJogador2.valorDasCartas() > 21){
                        System.out.println("Seu deck passou de 21 -> " + deckJogador2.valorDasCartas());
                        Jogo.this.saldoJogador1 -= Jogo.this.apostaJOG;
                        Jogo.this.acabaRodada = true;
                    }
                }
            }
        });
                
        passaVezBtn1.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                Jogo.this.vez = 1;
                JOptionPane.showMessageDialog(null, "Passou a vez");
            }
        });
        
        //APOSTAS DO JOGADOR
            this.apostaJOG = Double.parseDouble(JOptionPane.showInputDialog("Você tem R$ " + this.saldoJogador1 + ", quanto deseja apostar?"));
            if (this.saldoJogador1 < this.apostaJOG){
                JOptionPane.showMessageDialog(null, "Você não pode apostar mais do que tem", "Aposta elevada", JOptionPane.OK_OPTION);
            }
            this.acabaRodada = false;

            //pegar cartas JOGADOR (duas vezes pq sao duas cartas)
            deckJogador1.pegarCarta(deckjogo);
            deckJogador1.pegarCarta(deckjogo);
            
            //pegar cartas DEALER (duas vezes pq sao duas cartas)
            deckJogador2.pegarCarta(deckjogo);
            deckJogador2.pegarCarta(deckjogo);

        //Loop dos turnos do jogo(acontece ate alguem falir)
        /*do{
            
            
            while (true){
                System.out.println("SEU DECK:");
                System.out.println(deckjogador.toString());
                System.out.println("O deu deck esta com o valor de: "+ deckjogador.valorDasCartas());

                //MAO DO DEALER
                System.out.println("Mão do dealer: "+ deckDealer.getCarta(0).toString()+ "[SEGREDO]");

                //O que o jogador quer fazer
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
            
        }while (this.dinheiroJOG > 0);
        */
        //System.out.println("O JOGO ACABOU, O BOBAO FALIU");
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
