package factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoSacarTest {

    @Test
    void deveExecutarSacar(){
        IServico servico = ServicoBancoFactory.obterServico("Sacar");
        assertEquals("Você Sacou", servico.executar());
    }

    @Test
    void deveCancelarSacar(){
        IServico servico = ServicoBancoFactory.obterServico("Sacar");
        assertEquals("Você cancelou o Saque", servico.cancelar());
    }
}