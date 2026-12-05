package com.unpri.charactermanager.controller;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.util.List;

public class CharacterController {

    @FXML private TextField nameField;
    @FXML private Label nameCounter;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private ComboBox<CharacterType> filterCombo;

    @FXML private Button saveButton;
    @FXML private Button deleteButton;

    @FXML private Label countLabel;
    @FXML private Label messageLabel;
    @FXML private Label statusLabel;

    @FXML private VBox cardsBox;

    private final CharacterManager manager = new CharacterManager();

    private VBox selectedCard;
    private Character selectedCharacter;

    private static final String NORMAL_STYLE =
            "-fx-background-color: white;" +
            "-fx-padding: 15;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #DCE2E8;" +
            "-fx-border-radius: 8;";

    private static final String HOVER_STYLE =
            "-fx-background-color: #E8EFF8;" +
            "-fx-padding: 15;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #233755;" +
            "-fx-border-radius: 8;";

    private static final String SELECTED_STYLE =
            "-fx-background-color: #DCE8F5;" +
            "-fx-padding: 15;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #233755;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 8;";

    // ==================================
    // INITIALIZE
    // ==================================

    @FXML
    public void initialize() {

        typeCombo.getItems().setAll(CharacterType.values());

        filterCombo.getItems().clear();
        filterCombo.getItems().addAll(CharacterType.values());

        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(
                        1, 99, 1
                )
        );

        // Listener untuk perubahan nama
        nameField.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    int length = newValue.length();

                    nameCounter.setText(length + "/20");

                    saveButton.setDisable(
                            newValue.trim().isEmpty()
                            || length > 20
                    );

                    // Menghapus pesan error saat mengetik
                    messageLabel.setText("");
                }
        );

        saveButton.setDisable(true);
        deleteButton.setDisable(true);

        refreshCards();
    }

    // ==================================
    // SAVE CHARACTER
    // ==================================

    @FXML
    private void handleSave() {

        String name = nameField.getText().trim();

        CharacterType type = typeCombo.getValue();

        int level = levelSpinner.getValue();

        if (name.isEmpty()) {
            messageLabel.setText("Nama tidak boleh kosong.");
            return;
        }

        if (name.length() > 20) {
            messageLabel.setText("Nama maksimal 20 karakter.");
            return;
        }

        if (type == null) {
            messageLabel.setText("Silakan pilih role.");
            return;
        }
        
        if (type == CharacterType.MAGE && level > 60) {
            messageLabel.setText("MAGE maksimal level 60.");
            return;
        }

        if (manager.findByName(name) != null) {
            messageLabel.setText("Nama karakter sudah digunakan.");
            return;
        }

        Character character = new Character(name, type, level);

        boolean success = manager.addCharacter(character);

        if (success) {

            messageLabel.setText(
                    "Karakter berhasil ditambahkan."
            );

            statusLabel.setText("Status: Karakter tersimpan.");

            resetForm();
            refreshCards();

        } else {

            messageLabel.setText(
                    "Karakter gagal ditambahkan."
            );
        }
    }

    // ==================================
    // RESET FORM
    // ==================================

    private void resetForm() {

    nameField.clear();

    typeCombo.setValue(null);

    levelSpinner.getValueFactory().setValue(1);

    filterCombo.setValue(null);

    selectedCard = null;
    selectedCharacter = null;

    deleteButton.setDisable(true);

    refreshCards();
}

    // ==================================
    // KEY EVENT - ESCAPE
    // ==================================

   @FXML
private void handleNameKey(KeyEvent event) {

    if (event.getCode() == KeyCode.ESCAPE) {

        resetForm();

        messageLabel.setText("Form berhasil direset.");

        statusLabel.setText("Status: Form kosong.");

    } else if (event.getCode() == KeyCode.ENTER) {

        handleSave();
    }
}

    // ==================================
    // FILTER ROLE
    // ==================================

    @FXML
private void handleFilter() {

    selectedCard = null;
    selectedCharacter = null;
    deleteButton.setDisable(true);

    CharacterType selectedType = filterCombo.getValue();

    List<Character> filteredCharacters;

    if (selectedType == null) {
        filteredCharacters = manager.getAllCharacters();
    } else {
        filteredCharacters = manager.findByType(selectedType);
    }

    displayCards(filteredCharacters);

    countLabel.setText(
        filteredCharacters.size()
        + " dari "
        + manager.getTotalCharacters()
    );

    statusLabel.setText("Status: Filter aktif.");
}

    // ==================================
    // DISPLAY CARDS
    // ==================================

    private void refreshCards() {

        CharacterType selectedType = filterCombo.getValue();

        List<Character> characters;

        if (selectedType == null) {

            characters = manager.getAllCharacters();

        } else {

            characters = manager.findByType(selectedType);
        }

        displayCards(characters);

        countLabel.setText(
                characters.size()
                + " dari "
                + manager.getTotalCharacters()
        );
    }

    private void displayCards(List<Character> characters) {

        cardsBox.getChildren().clear();

        for (Character character : characters) {

            VBox card = new VBox(5);

            Label nameLabel = new Label(
                    "Nama: " + character.getName()
            );

            Label typeLabel = new Label(
                    "Role: " + character.getType()
            );

            Label levelLabel = new Label(
                    "Level: " + character.getLevel()
            );

            Label hpLabel = new Label(
                  "HP: " + character.getHp()
            );

            Label idLabel = new Label(
                   "ID: " + character.getId()
            );

            card.getChildren().addAll(
                    idLabel,
                    nameLabel,
                    typeLabel,
                    levelLabel,
                    hpLabel
            );

            card.setStyle(
                    card == selectedCard
                    ? SELECTED_STYLE
                    : NORMAL_STYLE
            );

            // MOUSE ENTERED
            card.setOnMouseEntered(event -> {

                if (card != selectedCard) {
                    card.setStyle(HOVER_STYLE);
                }
            });

            // MOUSE EXITED
            card.setOnMouseExited(event -> {

                if (card != selectedCard) {
                    card.setStyle(NORMAL_STYLE);
                }
            });

            // MOUSE CLICKED
            card.setOnMouseClicked(event -> {

                if (event.getClickCount() == 2) {

                    selectCard(card, character);

                    // Double-click menyalin nama
                    nameField.setText(character.getName());

                    nameField.requestFocus();

                } else if (event.getClickCount() == 1) {

                    if (selectedCard == card) {

                        selectedCard = null;
                        selectedCharacter = null;

                    } else {

                        selectCard(card, character);
                    }

                    updateSelection();
                }
            });

            cardsBox.getChildren().add(card);
        }

        updateSelection();
    }

    // ==================================
    // SELECT CARD
    // ==================================

    private void selectCard(
            VBox card,
            Character character
    ) {

        selectedCard = card;
        selectedCharacter = character;

        updateSelection();
    }

    private void updateSelection() {

        for (javafx.scene.Node node : cardsBox.getChildren()) {

            if (node instanceof VBox card) {

                if (card == selectedCard) {

                    card.setStyle(SELECTED_STYLE);

                } else {

                    card.setStyle(NORMAL_STYLE);
                }
            }
        }

        deleteButton.setDisable(
                selectedCharacter == null
        );
    }

    // ==================================
    // DELETE CHARACTER
    // ==================================

    @FXML
private void handleDelete() {

    if (selectedCharacter == null) {

        messageLabel.setText(
                "Pilih karakter yang ingin dihapus."
        );

        return;
    }

    String name = selectedCharacter.getName();

    boolean success = manager.removeCharacter(name);

    if (success) {

        messageLabel.setText(
                name + " berhasil dihapus."
        );

        statusLabel.setText("Status: Karakter dihapus.");

        selectedCard = null;
        selectedCharacter = null;

        deleteButton.setDisable(true);

        refreshCards();

    } else {

        messageLabel.setText(
                "Karakter gagal dihapus."
        );
    }
}

// Penutup class CharacterController
}