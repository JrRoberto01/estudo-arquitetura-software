package abstractfactory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarroTest {
    @Test
    void deveExibirMotorCombustao(){
        AbstractFactory family = new FactoryCombustao();
        Carro carro = new Carro(family);
        assertEquals("Motor Combustão", carro.mostrarInfoMotor());
    }

    @Test
    void deveExibirChassiCombustao(){
        AbstractFactory family = new FactoryCombustao();
        Carro carro = new Carro(family);
        assertEquals("Chassi Combustão", carro.mostrarInfoChassi());
    }

    @Test
    void deveExibirInteriorCombustao(){
        AbstractFactory family = new FactoryCombustao();
        Carro carro = new Carro(family);
        assertEquals("Interior Combustão", carro.mostrarInfoInterior());
    }

    @Test
    void deveExibirMotorEletrico(){
        AbstractFactory family = new FactoryEletrico();
        Carro carro = new Carro(family);
        assertEquals("Motor Elétrico", carro.mostrarInfoMotor());
    }

    @Test
    void deveExibirChassiEletrico(){
        AbstractFactory family = new FactoryEletrico();
        Carro carro = new Carro(family);
        assertEquals("Chassi Elétrico", carro.mostrarInfoChassi());
    }

    @Test
    void deveExibirInteriorEletrico(){
        AbstractFactory family = new FactoryEletrico();
        Carro carro = new Carro(family);
        assertEquals("Interior Elétrico", carro.mostrarInfoInterior());
    }

}