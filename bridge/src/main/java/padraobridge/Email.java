package padraobridge;

public class Email extends Notification{
    public Email(String messageContent){
        super(messageContent);
    }

    public String sendMessage(){
        return messageType.messageType() + this.messageContent;
    }
}
