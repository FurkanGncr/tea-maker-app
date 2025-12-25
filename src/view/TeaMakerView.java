package view;

import model.TeaMaker;
import decorator.*;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * TeaMakerView - GUI View (MVC Pattern)
 * Proje şemasına göre tasarlanmış arayüz
 */
public class TeaMakerView extends JFrame {

    // Butonlar
    private JButton filledButton;
    private JButton startButton;
    private JButton boilWaterButton;
    private JButton resetButton;
    private JButton totalCupsButton;

    // TextField - Fincan sayısı
    private JTextField cupsTextField;

    // LED'ler - State göstergeleri
    private JPanel idleLED;
    private JPanel makingTeaLED;
    private JPanel boilingWaterLED;
    private JPanel doneLED;

    // Mesaj paneli
    private JTextArea messageArea;

    // Gün ve Tarih
    private JLabel dayLabel;
    private JLabel dateLabel;

    // Aylık toplam fincan
    private JLabel totalCupsLabel;

    // Model referansı
    private TeaMaker teaMaker;

    // Renkler
    private static final Color ACTIVE_COLOR = Color.YELLOW;
    private static final Color INACTIVE_COLOR = new Color(200, 200, 200);

    /**
     * Constructor
     */
    public TeaMakerView() {
        setTitle("Tea Maker Application");
        setSize(600, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initComponents();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * GUI bileşenlerini oluşturur
     */
    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Üst kısım: FILLED + TextField + LED'ler
        mainPanel.add(createTopSection());
        mainPanel.add(Box.createVerticalStrut(10));

        // Sol butonlar + Sağ Total Cups
        mainPanel.add(createMiddleSection());
        mainPanel.add(Box.createVerticalStrut(10));

        // Mesaj alanı
        mainPanel.add(createMessageSection());
        mainPanel.add(Box.createVerticalStrut(10));

        // Alt kısım: Day, Date, Reset
        mainPanel.add(createBottomSection());

        add(mainPanel);
    }

    /**
     * Üst bölüm: FILLED butonu + TextField + LED'ler
     */
    private JPanel createTopSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new LineBorder(Color.BLACK, 2));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Sol: FILLED butonu
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.weightx = 0.3;
        gbc.weighty = 1.0;
        filledButton = new JButton("FILLED");
        filledButton.setFont(new Font("Arial", Font.BOLD, 18));
        filledButton.setBackground(new Color(150, 200, 150));
        panel.add(filledButton, gbc);

        // Orta üst: TextField
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridheight = 1;
        gbc.weightx = 0.7;
        gbc.weighty = 0.3;
        cupsTextField = new JTextField();
        cupsTextField.setFont(new Font("Arial", Font.BOLD, 24));
        cupsTextField.setHorizontalAlignment(JTextField.CENTER);
        cupsTextField.setText("0");
        cupsTextField.setBorder(new LineBorder(Color.BLACK, 2));
        panel.add(cupsTextField, gbc);

        // Orta alt: LED'ler
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weighty = 0.7;
        panel.add(createLEDPanel(), gbc);

        return panel;
    }

    /**
     * LED paneli
     */
    private JPanel createLEDPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 2, 2));

        idleLED = createLED("IDLE");
        makingTeaLED = createLED("MAKING TEA");
        boilingWaterLED = createLED("BOILING WATER");
        doneLED = createLED("DONE");

        panel.add(idleLED);
        panel.add(makingTeaLED);
        panel.add(boilingWaterLED);
        panel.add(doneLED);

        return panel;
    }

    /**
     * Tek LED oluşturur
     */
    private JPanel createLED(String text) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(INACTIVE_COLOR);
        panel.setBorder(new LineBorder(Color.BLACK, 1));

        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(label);

        return panel;
    }

    /**
     * Orta bölüm: START, Total Cups, BOIL WATER butonları
     */
    private JPanel createMiddleSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new LineBorder(Color.BLACK, 2));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Sol: START butonu (çay fincanı ikonu ile)
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.4;
        gbc.weighty = 0.5;
        gbc.gridheight = 1;
        startButton = new JButton();
        startButton.setLayout(new BorderLayout());

        // Çay fincanı ikonu
        JLabel teaIcon = new JLabel("\u2615", SwingConstants.CENTER);
        teaIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        startButton.add(teaIcon, BorderLayout.CENTER);

        JLabel startLabel = new JLabel("START", SwingConstants.CENTER);
        startLabel.setFont(new Font("Arial", Font.BOLD, 16));
        startButton.add(startLabel, BorderLayout.SOUTH);

        startButton.setBackground(new Color(180, 180, 180));
        panel.add(startButton, gbc);

        // Sağ üst: Total Cups butonu
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.6;
        gbc.weighty = 0.25;
        totalCupsButton = new JButton("Total Cups");
        totalCupsButton.setFont(new Font("Arial", Font.BOLD, 14));
        totalCupsButton.setBackground(new Color(255, 200, 100));
        panel.add(totalCupsButton, gbc);

        // Sağ orta: Total cups sayısı
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weighty = 0.25;
        totalCupsLabel = new JLabel("0", SwingConstants.CENTER);
        totalCupsLabel.setFont(new Font("Arial", Font.BOLD, 36));
        totalCupsLabel.setBorder(new LineBorder(Color.BLACK, 2));
        totalCupsLabel.setBackground(Color.WHITE);
        totalCupsLabel.setOpaque(true);
        panel.add(totalCupsLabel, gbc);

        // BOIL WATER butonu (tam genişlik)
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weighty = 0.5;
        boilWaterButton = new JButton("BOIL WATER");
        boilWaterButton.setFont(new Font("Arial", Font.BOLD, 18));
        boilWaterButton.setBackground(new Color(150, 150, 200));
        panel.add(boilWaterButton, gbc);

        return panel;
    }

    /**
     * Mesaj bölümü
     */
    private JPanel createMessageSection() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(Color.RED, 2),
                "Messages/Warnings/Notifications",
                0,
                0,
                new Font("Arial", Font.BOLD, 12),
                Color.RED
        ));

        messageArea = new JTextArea(6, 40);
        messageArea.setEditable(false);
        messageArea.setFont(new Font("Arial", Font.PLAIN, 12));
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setText("Machine is empty. Please fill it.");

        JScrollPane scrollPane = new JScrollPane(messageArea);
        panel.add(scrollPane);

        return panel;
    }

    /**
     * Alt bölüm: Day, Date, Reset
     */
    private JPanel createBottomSection() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(new LineBorder(Color.BLACK, 2));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Day
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.5;
        gbc.weighty = 1.0;
        JPanel dayPanel = new JPanel(new BorderLayout());
        dayPanel.setBorder(new LineBorder(Color.BLACK, 1));
        JLabel dayTitle = new JLabel("Day", SwingConstants.CENTER);
        dayTitle.setFont(new Font("Arial", Font.BOLD, 14));
        dayLabel = new JLabel("", SwingConstants.CENTER);
        dayLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        dayPanel.add(dayTitle, BorderLayout.NORTH);
        dayPanel.add(dayLabel, BorderLayout.CENTER);
        panel.add(dayPanel, gbc);

        // Date
        gbc.gridx = 1;
        gbc.gridy = 0;
        JPanel datePanel = new JPanel(new BorderLayout());
        datePanel.setBorder(new LineBorder(Color.BLACK, 1));
        JLabel dateTitle = new JLabel("Date", SwingConstants.CENTER);
        dateTitle.setFont(new Font("Arial", Font.BOLD, 14));
        dateLabel = new JLabel("", SwingConstants.CENTER);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        datePanel.add(dateTitle, BorderLayout.NORTH);
        datePanel.add(dateLabel, BorderLayout.CENTER);
        panel.add(datePanel, gbc);

        // Reset butonu
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        resetButton = new JButton("Reset");
        resetButton.setFont(new Font("Arial", Font.BOLD, 16));
        resetButton.setBackground(new Color(255, 150, 150));
        panel.add(resetButton, gbc);

        return panel;
    }

    /**
     * Model'den güncelleme alır
     */
    public void updateFromModel(TeaMaker teaMaker) {
        this.teaMaker = teaMaker;
        updateView();
    }

    /**
     * View'i günceller
     */
    private void updateView() {
        if (teaMaker == null) return;

        // LED'leri güncelle
        updateLEDs(teaMaker.getCurrentStateName());

        // Gün ve Tarih
        dayLabel.setText(teaMaker.getCurrentDay());
        dateLabel.setText(teaMaker.getCurrentDate());

        // Mesajı güncelle (Decorator Pattern)
        updateMessage();

        // Butonları enable/disable et
        updateButtons(teaMaker.getCurrentStateName());
    }

    /**
     * LED'leri günceller
     */
    private void updateLEDs(String currentState) {
        idleLED.setBackground(INACTIVE_COLOR);
        makingTeaLED.setBackground(INACTIVE_COLOR);
        boilingWaterLED.setBackground(INACTIVE_COLOR);
        doneLED.setBackground(INACTIVE_COLOR);

        switch (currentState) {
            case "IDLE":
                idleLED.setBackground(ACTIVE_COLOR);
                break;
            case "MAKING TEA":
                makingTeaLED.setBackground(ACTIVE_COLOR);
                break;
            case "BOILING WATER":
                boilingWaterLED.setBackground(ACTIVE_COLOR);
                break;
            case "DONE":
                doneLED.setBackground(ACTIVE_COLOR);
                break;
        }
    }

    /**
     * Mesajı Decorator Pattern ile oluşturur
     */
    private void updateMessage() {
        // Temel mesaj
        MessageComponent message = new BasicMessage(
                teaMaker.getCurrentDay(),
                teaMaker.getCurrentDate(),
                teaMaker.getCurrentStateName()
        );

        // Health warning
        int totalCupsToday = teaMaker.getTotalCupsToday();
        int threshold = 10;

        if (totalCupsToday >= threshold) {
            message = new HealthWarningDecorator(message, totalCupsToday, threshold);
        }

        String finalMessage = message.getMessage() + "\n\n" + teaMaker.getWarningMessage();
        messageArea.setText(finalMessage);
    }

    /**
     * Butonları enable/disable eder
     */
    private void updateButtons(String currentState) {
        boolean isProcessing = currentState.equals("MAKING TEA") ||
                currentState.equals("BOILING WATER");

        filledButton.setEnabled(!isProcessing);
        startButton.setEnabled(!isProcessing);
        boilWaterButton.setEnabled(!isProcessing);
    }

    /**
     * Total cups günceller
     */
    public void updateTotalCups(int total) {
        totalCupsLabel.setText(String.valueOf(total));
    }

    public JButton getFilledButton() {
        return filledButton;
    }

    public JButton getStartButton() {
        return startButton;
    }

    public JButton getBoilWaterButton() {
        return boilWaterButton;
    }

    public JButton getResetButton() {
        return resetButton;
    }

    public JButton getTotalCupsButton() {
        return totalCupsButton;
    }

    public JTextField getCupsTextField() {
        return cupsTextField;
    }
}