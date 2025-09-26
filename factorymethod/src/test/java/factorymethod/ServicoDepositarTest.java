package factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoDepositarTest {
    @Test
    void deveExecutarDepositar(){
        IServico servico = ServicoBancoFactory.obterServico("Depositar");
        assertEquals("Você Depositou", servico.executar());
    }

    @Test
    void deveCancelarDepositar(){
        IServico servico = ServicoBancoFactory.obterServico("Depositar");
        assertEquals("Você cancelou o Depósito", servico.cancelar());
    }
}