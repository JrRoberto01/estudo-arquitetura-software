package factorymethod;

public class ServicoSacar implements IServico {
    public String executar(){
        return "Você Sacou";
    }

    public String cancelar(){
        return "Você cancelou o Saque";
    }
}
