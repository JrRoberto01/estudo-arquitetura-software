package decorator;

public abstract class PersonagemDecorator implements Personagem {
    private Personagem personagem;
    public String personagemTipo;

    public PersonagemDecorator(Personagem personagem){
        this.personagem = personagem;
    }

    public String getHabilidades(){
        return this.personagem.getHabilidades();
    }

    public abstract String getNomePersonagemTipo();

    public String getPersonagemTipo(){
        return this.personagem.getPersonagemTipo() + "/" + this.getNomePersonagemTipo();
    }

}
