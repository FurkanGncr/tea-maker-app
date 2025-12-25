package state;

import model.TeaMaker;

/**
 * IDLE State - Makine dolu ve hazır durumda
 * Buradan START veya BOIL WATER butonlarına basılabilir
 */
public class IdleState implements MachineState {

    @Override
    public void onFilledButton(TeaMaker context, int cups) {
        // IDLE state'deyken tekrar FILLED'e basılırsa
        context.setWarningMessage("Machine is already filled and ready!");
    }

    @Override
    public void onStartButton(TeaMaker context) {
        // START butonuna basıldı - TEA state'ine geç
        context.setState(new TeaState());
        context.setWarningMessage("Making tea... Please wait.");

        // Timer'ı başlat
        context.startTimer(5000);
    }

    @Override
    public void onBoilWaterButton(TeaMaker context) {
        // BOIL WATER butonuna basıldı - BOILING_WATER state'ine geç
        context.setState(new BoilingWaterState());
        context.setWarningMessage("Boiling water... Please wait.");

        // Timer'ı başlat
        context.startTimer(3000);
    }

    @Override
    public void onResetButton(TeaMaker context) {
        // IDLE'dan RESET'e basılırsa EMPTY'ye dön
        context.setState(new EmptyState());
        context.setCupsInMachine(0);
        context.setWarningMessage("Machine has been reset. Please fill it again.");
    }

    @Override
    public void onTimerExpired(TeaMaker context) {
        // IDLE state'de timer olamaz
    }

    @Override
    public String getStateName() {
        return "IDLE";
    }
}