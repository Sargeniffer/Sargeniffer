package backend;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Card {
    enum Suit {HEARTS, DIAMONDS, CLUBS, SPADES}
    enum Rank {TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING, ACE}
    private final Suit suit;
    private final Rank rank;

    public Card (Suit suit, Rank rank){
        this.suit = suit;
        this.rank = rank;
    }

    public Rank getRank() {
        return rank;
    }


    @Override //polymorphism - declaring that the inherited class does the same thing as the super class but with a different behaviour
    public String toString(){

        return rank + " of " + suit;
    }

    public String getCardRepresentation() {
        String rankStr = switch (rank) {
            case TWO -> "2";
            case THREE -> "3";
            case FOUR -> "4";
            case FIVE -> "5";
            case SIX -> "6";
            case SEVEN -> "7";
            case EIGHT -> "8";
            case NINE -> "9";
            case TEN -> "10";
            case JACK -> "J";
            case QUEEN -> "Q";
            case KING -> "K";
            case ACE -> "A";
        };

        String suitStr = switch (suit) {
            case HEARTS -> "♥";
            case DIAMONDS -> "♦";
            case CLUBS -> "♣";
            case SPADES -> "♠";
        };
        return rankStr + suitStr;
    }

    public String[] getCardVisual() {
        String[] visual = new String[7];
        String rep = getCardRepresentation();
        String reset = "\u001b[0m";
        String bgColor = "\u001b[47m"; //White background

        visual[1] = bgColor + String.format(" %-2s       ", rep) + reset;
        visual[2] = bgColor + "           " + reset;
        visual[3] = bgColor + "           " + reset;
        visual[4] = bgColor + "           " + reset;
        visual[5] = bgColor + String.format("       %-2s ", rep) + reset;

        return visual;
    }
}


class Deck {
    private final List<Card> cards;

    public Deck(){
        cards = new ArrayList<>();
        for (Card.Suit suit : Card.Suit.values()) {
            for (Card.Rank rank : Card.Rank.values()) {
                cards.add(new Card(suit, rank));
            }
        }

        shuffle();
    }

    public void shuffle() {

        Collections.shuffle(cards);
    }

    public List<Card> deal() {
        return new ArrayList<>(cards);
    }

    static class Player {
        private final List<Card> hand;

        public Player() {
            hand = new ArrayList<>();
        }

        public void addCards(List<Card> cards) {
            hand.addAll(cards);
        }

        public Card playCard() {
            return hand.remove(0);
        }

        public int getHandSize() {
            return hand.size();
        }

        public boolean hasCards () {
            return !hand.isEmpty();
        }
    }

    public static class SnapGame {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            Deck deck = new Deck();
            List<Card> shuffledCards = deck.deal();

            Player player1 = new Player();
            Player player2 = new Player();

            for (int i = 0; i < shuffledCards.size(); i++) {
                if (i % 2 == 0) {
                    player1.addCards(Collections.singletonList(shuffledCards.get(i)));
                } else {
                    player2.addCards(Collections.singletonList(shuffledCards.get(i)));
                }
            }

            List<Card> pile = new ArrayList<>();
            while (player1.hasCards() && player2.hasCards()) {
                System.out.println("Player 1's turn... ");
                Card card1 = player1.playCard();
                pile.add(card1);
                printCard(card1.getCardVisual());
                System.out.println("Press enter to continue or type 'snap' if the top cards match: ");
                String input1 = scanner.nextLine();

                if (input1.equalsIgnoreCase("snap") && pile.size() > 1 && pile.get(pile.size() - 1).getRank() == pile.get(pile.size() - 2).getRank()) {
                    System.out.println("Player 1 wins the pile!");
                    player1.addCards(pile);
                    pile.clear();
                }

                System.out.println("Player 2's turn... ");
                Card card2 = player2.playCard();
                pile.add(card2);
                printCard(card2.getCardVisual());
                System.out.println("Press Enter to continue or type 'snap' if the top cards match: ");
                String input2 = scanner.nextLine();

                if (input2.equalsIgnoreCase("snap") && pile.size() > 1 && pile.get(pile.size() - 1).getRank() == pile.get(pile.size() - 2).getRank()) {
                    System.out.println("Player 2 wins the pile!");
                    player2.addCards(pile);
                    pile.clear();
                }

            }
            if (player1.getHandSize() > player2.getHandSize()) {
                System.out.println("Player 1 wins the game!");
            } else {
                System.out.println("Player 2 wins the game!");
            }

            scanner.close();
        }
        public static void printCard(String[] cardVisual) {
            for (String line : cardVisual) {
                System.out.println(line);
            }
        }

    }
}
