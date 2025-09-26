package padraobridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlertTest {
    @Test
    void alertSms(){
        Message messageType = new Alert();
        Sms sms = new Sms("Você recebeu um SMS");
        sms.setMessage(messageType);
        assertEquals("Alerta: Você recebeu um SMS", sms.sendMessage());
    }

    @Test
    void alertEmail(){
        Message messageType = new Alert();
        Email email = new Email("Você recebeu um Email");
        email.setMessage(messageType);
        assertEquals("Alerta: Você recebeu um Email", email.sendMessage());
    }
}