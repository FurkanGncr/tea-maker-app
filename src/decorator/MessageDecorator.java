package decorator;

/**
 * Decorator Pattern - Abstract Decorator
 * Tüm decorator'ların base sınıfı
 */
public abstract class MessageDecorator implements MessageComponent {

    protected MessageComponent wrappedMessage;

    /**
     * Constructor
     * @param wrappedMessage Sarmalanacak mesaj componenti
     */
    public MessageDecorator(MessageComponent wrappedMessage) {
        this.wrappedMessage = wrappedMessage;
    }

    @Override
    public String getMessage() {
        return wrappedMessage.getMessage();
    }
}