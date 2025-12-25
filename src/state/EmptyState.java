package state;

import model.TeaMaker;

/**
 * EMPTY State - Makine boş durumda
 * Başlangıç durumu budur
 */
public class EmptyState implements MachineState {

    @Override
    public void onFilledButton(TeaMaker context, int cups) {
        if (cups <= 0) {
            context.setWarningMessage("Please enter a valid number of cups!");
            return;
        }

        // Fincan sayısını kaydet
        context.setCupsInMachine(cups);

        // IDLE state'ine geç
        context.setState(new IdleState());
        context.setWarningMessage("Machine is ready! Press START or BOIL WATER.");
    }

    @Override
    public void onStartButton(TeaMaker context) {
        // EMPTY state'de START'a basılırsa uyarı göster
        context.setWarningMessage("WARNING: Machine is empty! Please fill it first.");
    }

    @Override
    public void onBoilWaterButton(TeaMaker context) {
        // EMPTY state'de BOIL WATER'a basılırsa uyarı göster
        context.setWarningMessage("WARNING: Machine is empty! Please fill it first.");
    }

    @Override
    public void onResetButton(TeaMaker context) {
        // Zaten EMPTY state'deyiz, bir şey yapmaya gerek yok
        context.setWarningMessage("Machine is already empty.");
    }

    @Override
    public void onTimerExpired(TeaMaker context) {
        // EMPTY state'de timer olamaz, bir şey yapma
    }

    @Override
    public String getStateName() {
        return "EMPTY";
    }
}