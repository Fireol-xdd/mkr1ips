public class CompressedMessage extends MessageDecorator {

    public CompressedMessage(Message message) {
        super(message);
    }

    @Override
    public String getContent() {
        return "[COMPRESSED] " + wrappedMessage.getContent();
    }
}