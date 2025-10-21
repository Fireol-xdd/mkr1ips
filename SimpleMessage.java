public class SimpleMessage implements Message {
    private String text;

    public SimpleMessage(String text) {
        this.text = text;
    }

    @Override
    public String getContent() {
        return text;
    }
}