public abstract class MessageDecorator implements Message {
    protected Message wrappedMessage;

    public MessageDecorator(Message message) {
        this.wrappedMessage = message;
    }

    @Override
    public abstract String getContent();
}