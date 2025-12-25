package state;
import model.TeaMaker;

/**
 * State Pattern
 * Her durum (Empty, Idle, Tea, BoilingWater, Done) bu interface'i implement eder
 */
public interface MachineState {

    /**
     * FILLED butonuna basıldığında çağrılır
     * @param context TeaMaker nesnesi (state'in sahibi)
     * @param cups Kullanıcının girdiği fincan sayısı
     */
    void onFilledButton(TeaMaker context, int cups);

    /**
     * START butonuna basıldığında çağrılır
     * @param context TeaMaker nesnesi
     */
    void onStartButton(TeaMaker context);

    /**
     * BOIL WATER butonuna basıldığında çağrılır
     * @param context TeaMaker nesnesi
     */
    void onBoilWaterButton(TeaMaker context);

    /**
     * RESET butonuna basıldığında çağrılır
     * @param context TeaMaker nesnesi
     */
    void onResetButton(TeaMaker context);

    /**
     * Timer bittiğinde çağrılır
     * @param context TeaMaker nesnesi
     */
    void onTimerExpired(TeaMaker context);

    /**
     * State'in adını döndürür (GUI'de gösterilmek için)
     * @return State adı (EMPTY, IDLE, TEA, BOILING_WATER, DONE)
     */
    String getStateName();
}
