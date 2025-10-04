package blackjack;

import java.util.ArrayList;
import java.util.Random;

public class Deck {

    ArrayList<Cartas> Cartas;

    public Deck() {
        this.Cartas = new ArrayList<>();
    }

    public void embaralhar(){
        ArrayList<Cartas>DeckTemporario = new ArrayList<>();
        Random random = new Random();
        int randomCartaindex = 0;
        final int tamanhooriginaldeck = this.Cartas.size(); //talvez nao funcione
        for (int i = 0; i < tamanhooriginaldeck; i++) {
            //gera index de carta aleatoria e coloca no deck temporario
            randomCartaindex =random.nextInt((this.Cartas.size()-1 - 0)+1)+0;
            DeckTemporario.add(this.Cartas.get(randomCartaindex));
            //remover carta colocada no decktemporario do deck original
            this.Cartas.remove(randomCartaindex);

        }
        this.Cartas = DeckTemporario;
    }

    public void criarDeckInteiro() {
        //gerar cartas
        for (Naipe naipe : Naipe.values()) {
            for (Valor valor : Valor.values()) {
                this.Cartas.add(new Cartas(valor, naipe));

            }
        }
    }

    @Override
    public String toString() {
        String ListaCartas = "";
        for (Cartas aCartas : this.Cartas) {
            ListaCartas += "\n" + aCartas.toString();
        }
return  ListaCartas;
    }

    public void removerCartas(int i ){
        this.Cartas.remove(i);
    }
    public Cartas getCarta(int i){
            return this.Cartas.get(i);
    }
    public void addCartas(Cartas addCarta){
        this.Cartas.add(addCarta);

    }

    public void pegarCarta(Deck vindoDe){
        this.Cartas.add(vindoDe.getCarta(0));
    }

    public int tamanhoDeck(){
        return this.Cartas.size();
    }

    public void moverTudoParaDeck(Deck moverPara){
        int thisTamanhoDeck = this.Cartas.size();

        for (int i = 0; i < thisTamanhoDeck; i++) {
            moverPara.addCartas(this.getCarta(i));
        }
        for (int i = 0; i < thisTamanhoDeck; i++) {
            this.removerCartas(0);
        }

    }

    public int valorDasCartas(){
        int valorTotal = 0;
        int as = 0;
        for (Cartas aCarta : this.Cartas){
            switch (aCarta.getValor()){
                case DOIS -> {
                    valorTotal+=  2;
                    break;
                }
                case TRES -> {
                    valorTotal+=  3;
                    break;
                }
                case QUATRO -> {
                    valorTotal+=  4;
                    break;
                }  case CINCO -> {
                    valorTotal+=  5;
                    break;
                } case SEIS -> {
                    valorTotal+=  6;
                    break;
                } case SETE -> {
                    valorTotal+=  7;
                    break;
                } case OITO -> {
                    valorTotal+=  8;
                    break;
                } case NOVE -> {
                    valorTotal+=  9;
                    break;
                } case DEZ -> {
                    valorTotal+=  10;
                    break;
                } case VALETE -> {
                    valorTotal+=  10;
                    break;
                } case RAINHA -> {
                    valorTotal+=  10;
                    break;
                } case REI -> {
                    valorTotal+=  10;
                    break;
                } case ÁS -> {
                   as += 1;
                    break;
                }
            }
            //Caso o jogador tenha um valor maior que dez o as valera 1 caso contrario tera valor de 11
            for (int i = 0; i < as; i++) {
                if(valorTotal>10){
                    valorTotal +=1;
                }
                else{
                    valorTotal+= 11;
                }
            }
        }
        return valorTotal;
    }



}


