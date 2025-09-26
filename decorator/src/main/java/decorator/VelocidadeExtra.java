package decorator;

public class VelocidadeExtra extends PersonagemDecorator{
    public VelocidadeExtra(Personagem personagem){
        super(personagem);
    }

    public String getNomePersonagemTipo(){
        return "Velocidade Extra";
    }
}
