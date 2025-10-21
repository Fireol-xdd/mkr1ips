public class Main {

    public static void main(String[] args) {

        String originalText = "Привіт! Це тестове повідомлення.";
        Message message = new SimpleMessage(originalText);

        System.out.println("ОРИГІНАЛЬНЕ ПОВІДОМЛЕННЯ:");
        System.out.println("   " + message.getContent());
        System.out.println();

        System.out.println("КРОК 1: Стиснення тексту");
        Message compressedMessage = new CompressedMessage(message);
        System.out.println("   " + compressedMessage.getContent());
        System.out.println();

        System.out.println("КРОК 2: Шифрування тексту");
        Message encryptedMessage = new EncryptedMessage(compressedMessage);
        System.out.println("   " + encryptedMessage.getContent());
        System.out.println();

        System.out.println("КРОК 3: Додавання дати та часу");
        Message timestampedMessage = new TimestampedMessage(encryptedMessage);
        System.out.println("   " + timestampedMessage.getContent());
        System.out.println();

        System.out.println("КРОК 4: Додавання автора");
        Message authorMessage = new AuthorMessage(timestampedMessage);
        System.out.println("   " + authorMessage.getContent());
        System.out.println();
    }
}