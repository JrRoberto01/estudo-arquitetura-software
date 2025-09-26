package factorymethod;

public class ServicoBancoFactory {
    public static IServico obterServico(String servico){
        Class classe = null;
        Object objeto = null;

        try{
            classe = Class.forName("factorymethod.Servico" + servico);
            objeto = classe.newInstance();
        }catch (Exception ex){
            throw new IllegalArgumentException("Serviço Inválido");
        };

        if(!(objeto instanceof IServico)){
            throw new IllegalArgumentException("Objeto Inválido");
        };
        return (IServico) objeto;
    };
}
