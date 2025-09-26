package decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonagemTest {

    @Test
    void PersonagemInvisibilidade(){
        Personagem personagem = new Invisibilidade(new PersonagemAtaque());
        assertEquals("Ataque/Invisibilidade", personagem.getPersonagemTipo());
    }

    @Test
    void PersonagemVelocidadeExtra(){
        Personagem personagem = new VelocidadeExtra(new PersonagemAtaque());
        assertEquals("Ataque/Velocidade Extra", personagem.getPersonagemTipo());
    }

    @Test
    void PersonagemInvisibilidadeVelocidadeExtra(){
        Personagem personagem = new Invisibilidade(new VelocidadeExtra(new PersonagemAtaque()));
        assertEquals("Ataque/Velocidade Extra/Invisibilidade", personagem.getPersonagemTipo());
    }
    @Test
    void PersonagemSemHabilidades(){
        Personagem personagem = new PersonagemAtaque();
        assertEquals("Ataque", personagem.getPersonagemTipo());
    }

}