package factorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServicoBancoFactoryTest {

    @Test
    void deveMostrarExcecaoServicoInvalido(){
        try{
            IServico servico = ServicoBancoFactory.obterServico("Emprestimo");
            fail();
        }catch (IllegalArgumentException e) {
            assertEquals("Serviço Inválido", e.getMessage());
        };
    };

    @Test
    void deveMostrarExcecaoObjetoInvalido(){
        try{
            IServico servico = ServicoBancoFactory.obterServico("Depositar");
            fail();
        }catch (IllegalArgumentException e){
            assertEquals("Objeto Inválido", e.getMessage());
        }
    }
}