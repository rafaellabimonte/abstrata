package estudo_classe_abstratas;

public class Pinguim extends Animal{

    public Pinguim(String nome) {
        super(nome);
    }

    @Override
    public void emitirSom() {
        String msg = String.format("O pinguim %s faz Kakakaka", getNome());
        System.out.println(msg);
    }
    
    
}
