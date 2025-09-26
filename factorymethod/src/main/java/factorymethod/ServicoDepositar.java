package factorymethod;

public class ServicoDepositar implements IServico{
    public String executar(){
        return "Você Depositou";
    }
    public String cancelar(){
        return "Você cancelou o Depósito";
    }
}
