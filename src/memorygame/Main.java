package memorygame;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            String name = JOptionPane.showInputDialog(
                null,
                "Enter your name:"
            );

            if (name == null || name.trim().isEmpty()) {
                return;
            }

            String[] modes = {
                "Symbol Matching",
                "Character + Number Matching",
                "Quiz Matching"
            };

            String selectedMode = (String) JOptionPane.showInputDialog(
                null,
                "Choose a game mode:",
                "Select Game Mode",
                JOptionPane.QUESTION_MESSAGE,
                null,
                modes,
                modes[0]
            );

            if (selectedMode == null) {
                return;
            }

            GameMode mode;

            switch (selectedMode) {
                case "Symbol Matching":
                    mode = GameMode.SYMBOL_MATCHING;
                    break;

                case "Character + Number Matching":
                    mode = GameMode.CHARACTER_NUMBER;
                    break;

                default:
                    mode = GameMode.QUIZ_MATCHING;
                    break;
            }

            Player player = new Player(name.trim());

            new GameBoard(player, mode);
        });
    }
}