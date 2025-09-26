package decorator;

public class Invisibilidade extends PersonagemDecorator{
    public Invisibilidade(Personagem personagem){
        super(personagem);
    }

    public String getNomePersonagemTipo(){
        return "Invisibilidade";
    }
}
