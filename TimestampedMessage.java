public class TimestampedMessage extends MessageDecorator {

    public TimestampedMessage(Message message) {
        super(message);
    }

    @Override
    public String getContent() {
        return "[TIMESTAMP] " + wrappedMessage.getContent();
    }
}