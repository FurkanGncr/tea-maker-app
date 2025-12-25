package state;

import model.TeaMaker;

/**
 * TEA State - Çay yapılıyor
 * Timer çalışıyor, bitince DONE state'ine geçilecek
 * Bu state'de butonlar disabled olmalı
 */
public class TeaState implements MachineState {

    @Override
    public void onFilledButton(TeaMaker context, int cups) {
        // TEA state'deyken butonlar disabled olmalı
        context.setWarningMessage("Please wait, tea is being prepared...");
    }

    @Override
    public void onStartButton(TeaMaker context) {
        // TEA state'deyken butonlar disabled olmalı
        context.setWarningMessage("Please wait, tea is being prepared...");
    }

    @Override
    public void onBoilWaterButton(TeaMaker context) {
        // TEA state'deyken butonlar disabled olmalı
        context.setWarningMessage("Please wait, tea is being prepared...");
    }

    @Override
    public void onResetButton(TeaMaker context) {
        // TEA state'deyken RESET'e izin verebiliriz
        context.stopTimer();
        context.setState(new EmptyState());
        context.setCupsInMachine(0);
        context.setWarningMessage("Tea making cancelled. Machine reset.");
    }

    @Override
    public void onTimerExpired(TeaMaker context) {
        // Timer bitti - DONE state'ine geç
        context.setState(new DoneState());
        context.setWarningMessage("Tea is ready! Enjoy your tea.");

        // Veritabanına kaydet
        context.saveCupsToDatabase();
    }

    @Override
    public String getStateName() {
        return "MAKING TEA";
    }
}