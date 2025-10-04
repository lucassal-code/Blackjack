package blackjack;

public class Cartas {
   private Valor valor;
   private Naipe naipe;


   //construtor vazio
    public Cartas() {

    }
    //Construtor dos objetos
    public Cartas(Valor valor, Naipe naipe) {
        this.valor = valor;
        this.naipe = naipe;
    }


    //retornar o valor de "valor" e de "naipe"
    @Override
    public String toString() {
        return "Cartas{" +
                "valor=" + valor +
                ", naipe=" + naipe +
                '}';
    }


    //GETTERS
    public Valor getValor() {
        return valor;
    }

    public Naipe getNaipe() {
        return naipe;
    }
}
