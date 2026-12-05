
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Membuat pengelola karakter
        CharacterManager manager = new CharacterManager();

        // Menambahkan karakter
        manager.addCharacter(
            new Character("Arthas", CharacterType.WARRIOR, 20)
        );

        manager.addCharacter(
            new Character("Luna", CharacterType.MAGE, 30)
        );

        manager.addCharacter(
            new Character("Robin", CharacterType.ARCHER, 15)
        );
     
        // manager.addCharacter(
//     new Character("Elena", CharacterType.HEALER, 25)
// );

// manager.addCharacter(
//     new Character("Drake", CharacterType.WARRIOR, 40)
// );

        // Menjalankan GUI melalui Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {

            MainWindow window = new MainWindow(manager);

            window.setVisible(true);

        });
    }
}

