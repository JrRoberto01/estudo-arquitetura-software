package configapplication;

public class Parameters {

    private Parameters(){};

    private static Parameters instance = new Parameters();
    public static  Parameters getInstance(){ //Criando metodo que dara acesso publico a classe
        return instance;
    };

    private String databaseName;
    private String databasePassword;

    public String getDatabaseName() {
        return databaseName;
    }

    public void setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
    }

    public String getDatabasePassword() {
        return databasePassword;
    }

    public void setDatabasePassword(String databasePassword) {
        this.databasePassword = databasePassword;
    }
}
