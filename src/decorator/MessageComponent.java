package decorator;

/**
 * Decorator Pattern
 * Mesaj bileşenleri için temel interface
 */
public interface MessageComponent {

    /**
     * Tam mesajı döndürür
     * @return Formatlanmış mesaj string'i
     */
    String getMessage();
}