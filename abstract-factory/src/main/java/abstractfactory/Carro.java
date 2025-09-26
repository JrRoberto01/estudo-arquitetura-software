package abstractfactory;

public class Carro {
    private Motor motor;
    private Chassi chassi;
    private Interior interior;

    public Carro (AbstractFactory family){
        this.chassi = family.createChassi();
        this.motor = family.createMotor();
        this.interior = family.createInterior();
    }

    public String mostrarInfoMotor(){
        return this.motor.mostrarMotor();
    }

    public String mostrarInfoChassi(){
        return this.chassi.mostrarChassi();
    }

    public String mostrarInfoInterior(){
        return this.interior.mostrarInterior();
    }
}
