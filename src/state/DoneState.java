package state;

import model.TeaMaker;

/**
 * DONE State - İşlem tamamlandı
 * Çay hazır veya su kaynatıldı
 * Butonlar tekrar aktif olmalı
 */
public class DoneState implements MachineState {

    @Override
    public void onFilledButton(TeaMaker context, int cups) {
        // DONE state'den tekrar FILLED'e basılırsa
        context.setWarningMessage("Please RESET the machine first before refilling.");
    }

    @Override
    public void onStartButton(TeaMaker context) {
        // DONE state'de START'a basılırsa
        context.setWarningMessage("Please RESET the machine first before starting again.");
    }

    @Override
    public void onBoilWaterButton(TeaMaker context) {
        // DONE state'de BOIL WATER'a basılırsa
        context.setWarningMessage("Please RESET the machine first before boiling water again.");
    }

    @Override
    public void onResetButton(TeaMaker context) {
        // RESET butonuna basıldı - EMPTY state'ine dön
        context.setState(new EmptyState());
        context.setCupsInMachine(0);
        context.setWarningMessage("Machine has been reset. Ready for new operation.");
    }

    @Override
    public void onTimerExpired(TeaMaker context) {
        // DONE state'de timer olamaz
    }

    @Override
    public String getStateName() {
        return "DONE";
    }
}