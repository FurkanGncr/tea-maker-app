package controller;

import model.TeaMaker;
import view.TeaMakerView;
import observer.ViewObserver;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * TeaMakerController - MVC Controller
 * View ve Model arasındaki iletişimi yönetir
 * Kullanıcı aksiyonlarını Model'e iletir
 */
public class TeaMakerController {

    private TeaMaker model;
    private TeaMakerView view;
    private ViewObserver viewObserver;


    public TeaMakerController(TeaMaker model, TeaMakerView view) {
        this.model = model;
        this.view = view;

        this.viewObserver = new ViewObserver(view);
        model.addObserver(viewObserver);

        initController();

        model.setState(model.getCurrentState());
    }

    /**
     * Controller'ı initialize eder
     */
    private void initController() {

        // FILLED butonu - Makineyi doldur
        view.getFilledButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleFilledButton();
            }
        });

        // START butonu - Çay yapmaya başla
        view.getStartButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleStartButton();
            }
        });

        // BOIL WATER butonu - Su kaynat
        view.getBoilWaterButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleBoilWaterButton();
            }
        });

        // RESET butonu - Makineyi sıfırla
        view.getResetButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleResetButton();
            }
        });

        // TOTAL CUPS butonu - Aylık toplam fincanları göster
        view.getTotalCupsButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleTotalCupsButton();
            }
        });
    }

    /**
     * FILLED butonuna basıldığında
     */
    private void handleFilledButton() {
        try {
            // TextField'dan fincan sayısını al
            String cupsText = view.getCupsTextField().getText().trim();

            if (cupsText.isEmpty()) {
                JOptionPane.showMessageDialog(view,
                        "Please enter the number of cups!",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            int cups = Integer.parseInt(cupsText);

            if (cups <= 0) {
                JOptionPane.showMessageDialog(view,
                        "Number of cups must be greater than 0!",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Model'e fincan sayısını gönder
            model.pressFilledButton(cups);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view,
                    "Please enter a valid number!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * START butonuna basıldığında
     */
    private void handleStartButton() {
        model.pressStartButton();
    }

    /**
     * BOIL WATER butonuna basıldığında
     */
    private void handleBoilWaterButton() {
        model.pressBoilWaterButton();
    }

    /**
     * RESET butonuna basıldığında
     */
    private void handleResetButton() {
        // TextField'ı temizle
        view.getCupsTextField().setText("");

        // Model'e reset komutu gönder
        model.pressResetButton();
    }

    /**
     * TOTAL CUPS butonuna basıldığında
     */
    private void handleTotalCupsButton() {
        // Aylık toplam fincan sayısını al
        int totalCups = model.getTotalCupsThisMonth();

        // View'de göster
        view.updateTotalCups(totalCups);

        // Bilgilendirme mesajı
        JOptionPane.showMessageDialog(view,
                "Total cups consumed this month: " + totalCups,
                "Monthly Total",
                JOptionPane.INFORMATION_MESSAGE);
    }
}