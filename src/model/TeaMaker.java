package model;

import state.*;
import observer.StateObserver;
import database.DatabaseManager;
import javax.swing.Timer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * TeaMaker - Ana Model Sınıfı (MVC Pattern)
 * State Pattern'in Context'i
 * Observer Pattern'in Subject'i
 */
public class TeaMaker {

    // State Pattern - mevcut durum
    private MachineState currentState;

    // Observer Pattern - state değişikliklerini dinleyenler
    private List<StateObserver> observers;

    // Makine verileri
    private int cupsInMachine;      // Makinedeki fincan sayısı
    private String warningMessage;   // Kullanıcıya gösterilecek mesaj

    // Timer (çay yapma / su kaynatma için)
    private Timer timer;

    // Database manager
    private DatabaseManager dbManager;

    /**
     * Constructor - Başlangıç durumu EMPTY
     */
    public TeaMaker() {
        this.currentState = new EmptyState();
        this.observers = new ArrayList<>();
        this.cupsInMachine = 0;
        this.warningMessage = "Machine is empty. Please fill it.";
        this.dbManager = new DatabaseManager();
    }

    /**
     * State'i değiştirir ve observer'ları bilgilendirir
     */
    public void setState(MachineState newState) {
        this.currentState = newState;
        notifyObservers();
    }

    public MachineState getCurrentState() {
        return currentState;
    }

    public String getCurrentStateName() {
        return currentState.getStateName();
    }


    public void pressFilledButton(int cups) {
        currentState.onFilledButton(this, cups);
    }

    public void pressStartButton() {
        currentState.onStartButton(this);
    }

    public void pressBoilWaterButton() {
        currentState.onBoilWaterButton(this);
    }

    public void pressResetButton() {
        currentState.onResetButton(this);
    }


    /**
     * Timer başlatır
     */
    public void startTimer(int milliseconds) {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }

        timer = new Timer(milliseconds, e -> {
            currentState.onTimerExpired(this);
            timer.stop();
        });

        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Timer'ı durdurur
     */
    public void stopTimer() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
    }


    /**
     * Observer ekler
     */
    public void addObserver(StateObserver observer) {
        observers.add(observer);
    }

    /**
     * Observer çıkarır
     */
    public void removeObserver(StateObserver observer) {
        observers.remove(observer);
    }

    /**
     * Tüm observer'ları bilgilendirir
     */
    private void notifyObservers() {
        for (StateObserver observer : observers) {
            observer.onStateChanged(this);
        }
    }


    /**
     * Fincan sayısını ve tarihi veritabanına kaydeder
     */
    public void saveCupsToDatabase() {
        LocalDate today = LocalDate.now();
        dbManager.insertCupRecord(cupsInMachine, today);
    }

    /**
     * Bu ayki toplam fincan sayısını veritabanından getirir
     */
    public int getTotalCupsThisMonth() {
        return dbManager.getTotalCupsThisMonth();
    }

    /**
     * Bugünkü toplam fincan sayısını veritabanından getirir
     */
    public int getTotalCupsToday() {
        return dbManager.getTotalCupsToday();
    }


    public int getCupsInMachine() {
        return cupsInMachine;
    }

    public void setCupsInMachine(int cups) {
        this.cupsInMachine = cups;
        notifyObservers();
    }

    public String getWarningMessage() {
        return warningMessage;
    }

    public void setWarningMessage(String message) {
        this.warningMessage = message;
        notifyObservers();
    }

    /**
     * Günün adını döndürür
     */
    public String getCurrentDay() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE", Locale.ENGLISH);
        return LocalDateTime.now().format(formatter);
    }

    /**
     * Tarihi döndürür
     */
    public String getCurrentDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(formatter);
    }
}