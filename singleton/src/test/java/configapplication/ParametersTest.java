package configapplication;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParametersTest {
    @Test
    public void deveRetornarNomeDatabase(){
        Parameters.getInstance().setDatabaseName("Postgres");
        assertEquals("Postgres", Parameters.getInstance().getDatabaseName());
    }

    @Test
    public void deveRetornarSenhaDatabase(){
        Parameters.getInstance().setDatabasePassword("12345");
        assertEquals("12345", Parameters.getInstance().getDatabasePassword());
    }
}