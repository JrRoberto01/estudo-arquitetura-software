package abstractfactory;

public interface AbstractFactory {
    Motor createMotor();
    Chassi createChassi();
    Interior createInterior();
}
