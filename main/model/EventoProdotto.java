package model;

public class EventoProdotto {
	public final Prodotto prodotto;   
    public final String messaggio;    

    public EventoProdotto(Prodotto prodotto, String messaggio) {
        this.prodotto = prodotto;
        this.messaggio = messaggio;
    }

    public Prodotto getProdotto() {
        return prodotto;
    }

    public String getMessaggio() {
        return messaggio;
    }

    @Override
    public String toString() {
        return prodotto.getNome() + ": " + messaggio;
    }
}
