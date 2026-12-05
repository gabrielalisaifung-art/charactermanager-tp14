
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {

    private CharacterManager characterManager;

    private JPanel characterPanel;
    private JLabel statisticsLabel;

    public MainWindow(CharacterManager characterManager) {

        this.characterManager = characterManager;

        setTitle("Character Manager - TP8");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel utama
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Judul aplikasi
        JLabel titleLabel = new JLabel(
            "CHARACTER MANAGER",
            SwingConstants.CENTER
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Panel daftar karakter
        characterPanel = new JPanel();
        characterPanel.setLayout(
            new BoxLayout(characterPanel, BoxLayout.Y_AXIS)
        );

        JScrollPane scrollPane = new JScrollPane(characterPanel);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Statistik rata-rata level
        statisticsLabel = new JLabel(
            "Rata-rata Level: 0",
            SwingConstants.CENTER
        );

        statisticsLabel.setFont(
            new Font("Arial", Font.BOLD, 16)
        );

        mainPanel.add(statisticsLabel, BorderLayout.SOUTH);

        add(mainPanel);

        // Tampilkan data karakter
        refreshCharacterList();
    }

    public void refreshCharacterList() {

        characterPanel.removeAll();

        List<Character> characters =
            characterManager.getCharacters();

        // Perulangan untuk menampilkan karakter
        for (Character character : characters) {

            JLabel characterLabel = new JLabel(
                character.toString()
            );

            characterLabel.setFont(
                new Font("Arial", Font.PLAIN, 15)
            );

            characterLabel.setBorder(
                BorderFactory.createEmptyBorder(8, 5, 8, 5)
            );

            characterPanel.add(characterLabel);
        }

        // Menghitung rata-rata level
        double average =
            characterManager.getAverageLevel();

        statisticsLabel.setText(
            String.format("Rata-rata Level: %.2f", average)
        );

        characterPanel.revalidate();
        characterPanel.repaint();
    }
}
