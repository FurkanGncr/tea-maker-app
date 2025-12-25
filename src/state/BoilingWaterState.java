package state;

import model.TeaMaker;

/**
 * BOILING_WATER State - Su kaynatılıyor
 * Timer çalışıyor, bitince DONE state'ine geçilecek
 * Bu state'de butonlar disabled olmalı
 */
public class BoilingWaterState implements MachineState {

    @Override
    public void onFilledButton(TeaMaker context, int cups) {
        // BOILING_WATER state'deyken butonlar disabled olmalı
        context.setWarningMessage("Please wait, water is boiling...");
    }

    @Override
    public void onStartButton(TeaMaker context) {
        // BOILING_WATER state'deyken butonlar disabled olmalı
        context.setWarningMessage("Please wait, water is boiling...");
    }

    @Override
    public void onBoilWaterButton(TeaMaker context) {
        // BOILING_WATER state'deyken butonlar disabled olmalı
        context.setWarningMessage("Please wait, water is boiling...");
    }

    @Override
    public void onResetButton(TeaMaker context) {
        // BOILING_WATER state'deyken RESET'e izin verebiliriz
        context.stopTimer();
        context.setState(new EmptyState());
        context.setCupsInMachine(0);
        context.setWarningMessage("Boiling cancelled. Machine reset.");
    }

    @Override
    public void onTimerExpired(TeaMaker context) {
        // Timer bitti - DONE state'ine geç
        context.setState(new DoneState());
        context.setWarningMessage("Water is ready!");

        // Veritabanına kaydet
        context.saveCupsToDatabase();
    }

    @Override
    public String getStateName() {
        return "BOILING WATER";
    }
}