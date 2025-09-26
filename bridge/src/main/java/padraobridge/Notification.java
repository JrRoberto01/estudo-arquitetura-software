package padraobridge;

public abstract class Notification {
    protected Message messageType;
    protected String messageContent;

    public Notification(String messageContent){
        this.messageContent = messageContent;
    }

    public void setMessage(Message messageType){
        this.messageType = messageType;
    }

    public void setMessageContent(String messageContent){
        this.messageContent = messageContent;
    }

    public abstract String sendMessage();
}
