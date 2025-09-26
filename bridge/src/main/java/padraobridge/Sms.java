package padraobridge;

public class Sms extends Notification{
    public Sms(String messageContent){
        super(messageContent);
    }

    public String sendMessage(){
        return messageType.messageType() + this.messageContent;
    }
}
