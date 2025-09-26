package abstractfactory;

public class FactoryCombustao implements AbstractFactory{
    @Override
    public Chassi createChassi(){
        return new ChassiCombustao();
    }

    @Override
    public Motor createMotor(){
        return new MotorCombustao();
    }

    @Override
    public Interior createInterior(){
        return new InteriorCombustao();
    }
}
