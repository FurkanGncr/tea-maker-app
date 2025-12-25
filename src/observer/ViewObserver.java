package observer;

import model.TeaMaker;
import view.TeaMakerView;

/**
 * Observer Pattern
 * TeaMaker'daki değişiklikleri dinler ve View'i günceller
 */
public class ViewObserver implements StateObserver {

    private TeaMakerView view;

    /**
     * Constructor
     * @param view Güncellenecek view
     */
    public ViewObserver(TeaMakerView view) {
        this.view = view;
    }

    /**
     * TeaMaker'ın state'i değiştiğinde çağrılır
     * View'i günceller
     */
    @Override
    public void onStateChanged(TeaMaker teaMaker) {
        view.updateFromModel(teaMaker);
    }
}