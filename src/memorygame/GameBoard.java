package memorygame;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

public class GameBoard extends JFrame {

    private Player player;
    private GameMode mode;

    private ArrayList<Card> cards;
    private ArrayList<JButton> buttons;

    private JLabel scoreLabel;
    private JLabel movesLabel;

    private int firstSelected = -1;
    private int secondSelected = -1;
    private boolean waiting = false;

    public GameBoard(Player player, GameMode mode) {
        this.player = player;
        this.mode = mode;

        cards = new ArrayList<>();
        buttons = new ArrayList<>();

        createCards();
        Collections.shuffle(cards);

        setTitle("Memory Matching Game");
        setSize(650, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
            "Memory Matching Game - " + mode,
            SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        add(heading, BorderLayout.NORTH);

        JPanel cardPanel = new JPanel(new GridLayout(4, 4, 8, 8));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (int i = 0; i < cards.size(); i++) {
            JButton button = new JButton("?");
            button.setFont(new Font("Arial", Font.BOLD, 22));
            button.setFocusPainted(false);

            final int index = i;

            button.addActionListener(e -> selectCard(index));

            buttons.add(button);
            cardPanel.add(button);
        }

        add(cardPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1));

        scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);
        movesLabel = new JLabel("Moves: 0", SwingConstants.CENTER);

        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        movesLabel.setFont(new Font("Arial", Font.BOLD, 16));

        bottomPanel.add(scoreLabel);
        bottomPanel.add(movesLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void createCards() {

        
if (mode == GameMode.SYMBOL_MATCHING) {

    String[][] imagePairs = {
        {"heart1.png", "heart2.png"},
        {"star1.png", "star2.png"},
        {"crown1.png", "crown2.png"},
        {"football1.png", "football2.png"},
        {"flower1.png", "flower2.png"},
        {"leaf1.png", "leaf2.png"},
        {"car1.png", "car2.png"},
        {"cat1.png", "cat2.png"}
    };

    for (String[] pair : imagePairs) {
        cards.add(new SymbolCard(pair[0]));
        cards.add(new SymbolCard(pair[1]));
    }
}


        else if (mode == GameMode.CHARACTER_NUMBER) {

            String[] characters = {
                "A", "B", "C", "D", "E", "F", "G", "H"
            };

            for (int i = 0; i < characters.length; i++) {
                cards.add(new CharacterNumberCard(characters[i], true));
                cards.add(new CharacterNumberCard(
                    String.valueOf(i + 1), false
                ));
            }
        }

        else if (mode == GameMode.QUIZ_MATCHING) {

            String[][] pairs = {
                {"1 + 1", "2"},
                {"2 + 1", "3"},
                {"2 + 2", "4"},
                {"3 + 2", "5"},
                {"3 + 3", "6"},
                {"4 + 3", "7"},
                {"4 + 4", "8"},
                {"5 + 4", "9"}
            };

            for (String[] pair : pairs) {
                cards.add(new QuizCard(pair[0], pair[1], true));
                cards.add(new QuizCard(pair[1], pair[0], false));
            }
        }
    }

    private void selectCard(int index) {

        if (waiting || cards.get(index).isMatched()
                || cards.get(index).isRevealed()) {
            return;
        }

        Card card = cards.get(index);
        card.setRevealed(true);
        showCard(index);

        if (firstSelected == -1) {
            firstSelected = index;
        } else {
            secondSelected = index;
            player.increaseMoves();
            updateLabels();
            checkMatch();
        }
    }

    private void showCard(int index) {

        Card card = cards.get(index);
        JButton button = buttons.get(index);

        button.setText("");
        button.setIcon(null);

        
if (card instanceof SymbolCard) {

    SymbolCard symbolCard = (SymbolCard) card;

    java.net.URL imageURL = getClass().getResource(
        "/images/" + symbolCard.getImagePath()
    );

    if (imageURL != null) {

        ImageIcon originalIcon = new ImageIcon(imageURL);

        Image image = originalIcon.getImage().getScaledInstance(
            90, 75, Image.SCALE_SMOOTH
        );

        button.setIcon(new ImageIcon(image));

    } else {
        button.setText("Image missing");
    }
}


        else if (card instanceof CharacterNumberCard) {

            CharacterNumberCard characterCard =
                (CharacterNumberCard) card;

            button.setText(characterCard.getValue());
        }

        else if (card instanceof QuizCard) {

            QuizCard quizCard = (QuizCard) card;
            button.setText("<html><center>"
                + quizCard.getContent()
                + "</center></html>");
        }
    }

    private boolean cardsMatch(Card first, Card second) {

        if (first instanceof SymbolCard && second instanceof SymbolCard) {
            return ((SymbolCard) first).matches((SymbolCard) second);
        }

        if (first instanceof CharacterNumberCard
                && second instanceof CharacterNumberCard) {
            return ((CharacterNumberCard) first)
                .matches((CharacterNumberCard) second);
        }

        if (first instanceof QuizCard && second instanceof QuizCard) {
            return ((QuizCard) first).matches((QuizCard) second);
        }

        return false;
    }

    private void checkMatch() {

        Card first = cards.get(firstSelected);
        Card second = cards.get(secondSelected);

        if (cardsMatch(first, second)) {

            first.setMatched(true);
            second.setMatched(true);

            player.increaseScore();

            buttons.get(firstSelected).setEnabled(false);
            buttons.get(secondSelected).setEnabled(false);

            updateLabels();
            resetSelection();

            if (isGameComplete()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Congratulations, " + player.getName()
                    + "!\nYour final score is: " + player.getScore()
                    + "\nTotal moves: " + player.getMoves()
                );
            }

        } else {

            waiting = true;

            Timer timer = new Timer(900, e -> {
                hideCard(firstSelected);
                hideCard(secondSelected);
                resetSelection();
                waiting = false;
            });

            timer.setRepeats(false);
            timer.start();
        }
    }

    private void hideCard(int index) {

        cards.get(index).setRevealed(false);

        JButton button = buttons.get(index);
        button.setText("?");
        button.setIcon(null);
    }

    private void resetSelection() {
        firstSelected = -1;
        secondSelected = -1;
    }

    private void updateLabels() {
        scoreLabel.setText("Score: " + player.getScore());
        movesLabel.setText("Moves: " + player.getMoves());
    }

    private boolean isGameComplete() {

        for (Card card : cards) {
            if (!card.isMatched()) {
                return false;
            }
        }

        return true;
    }
}