package padraobridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WarningTest {
    @Test
    void warningSms(){
        Message messageType = new Warning();
        Sms sms = new Sms("Você recebeu um SMS");
        sms.setMessage(messageType);
        assertEquals("Aviso: Você recebeu um SMS", sms.sendMessage());
    }

    @Test
    void warningEmail(){
        Message messageType = new Warning();
        Email email = new Email("Você recebeu um Email");
        email.setMessage(messageType);
        assertEquals("Aviso: Você recebeu um Email", email.sendMessage());
    }
}