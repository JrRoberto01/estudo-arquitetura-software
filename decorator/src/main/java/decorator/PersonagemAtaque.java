package decorator;

public class PersonagemAtaque implements Personagem{
    public String habilidades;

    public PersonagemAtaque(){}
    public PersonagemAtaque(String habilidades){
        this.habilidades = habilidades;
    }

    public String getHabilidades(){
        return habilidades;
    }

    public String getPersonagemTipo(){
        return "Ataque";
    }
}
