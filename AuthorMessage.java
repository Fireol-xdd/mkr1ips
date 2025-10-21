public class AuthorMessage extends MessageDecorator {
    private String author;

    public AuthorMessage(Message message, String author) {
        super(message);
        this.author = author;
    }

    public AuthorMessage(Message message) {
        this(message, "Пінчук Тарас");
    }

    @Override
    public String getContent() {
        return "[AUTHOR: " + author + "] " + wrappedMessage.getContent();
    }
}