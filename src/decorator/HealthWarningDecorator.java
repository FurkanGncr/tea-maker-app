package decorator;

/**
 * Decorator Pattern
 * Günlük fincan sayısı eşik değeri aşılırsa sağlık uyarısı ekler
 */
public class HealthWarningDecorator extends MessageDecorator {

    private int totalCupsToday;
    private int threshold;


    public HealthWarningDecorator(MessageComponent wrappedMessage,
                                  int totalCupsToday,
                                  int threshold) {
        super(wrappedMessage);
        this.totalCupsToday = totalCupsToday;
        this.threshold = threshold;
    }

    @Override
    public String getMessage() {
        String baseMessage = wrappedMessage.getMessage();

        // Eğer eşik aşılmışsa uyarı ekle
        if (totalCupsToday >= threshold) {
            return baseMessage + "\n" +
                    "HEALTH WARNING\n" +
                    "The number of total cups today has reached to " + totalCupsToday + "!\n" +
                    "Consider reducing your tea consumption.";
        }

        return baseMessage;
    }
}