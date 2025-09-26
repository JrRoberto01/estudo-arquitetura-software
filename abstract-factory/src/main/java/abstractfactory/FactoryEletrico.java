package abstractfactory;

public class FactoryEletrico implements AbstractFactory{
    @Override
    public ChassiEletrico createChassi(){
        return new ChassiEletrico();
    }

    @Override
    public Motor createMotor(){
        return new MotorEletrico();
    }

    @Override
    public Interior createInterior(){
        return new InteriorEletrico();
    }
}
