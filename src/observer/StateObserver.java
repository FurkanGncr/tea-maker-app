package observer;

import model.TeaMaker;

/**
 * Observer Pattern - Observer Interface
 * State değiştiğinde bilgilendirilmek isteyen sınıflar bu interface'i implement eder
 */
public interface StateObserver {

    /**
     * TeaMaker'ın state'i değiştiğinde çağrılır
     * @param teaMaker Güncellenmiş TeaMaker nesnesi
     */
    void onStateChanged(TeaMaker teaMaker);
}