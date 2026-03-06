package classesandobjects;

import java.util.Random;

public class TeenPatiC {
    public String playerName;
    public String card1;
    public String card2;
    public String card3;
    private static String deck[] = new String[52];

    public static void shuffle(int shuffleCount) {
        int start, end;

        for (int shuffle = 1; shuffle <= shuffleCount; shuffle++) {
            if (shuffle == 1) {
                start = 0;
                end = deck.length - 1;
            } else {
                start = (int) (Math.random() * 26) + 1;
                end = new Random().nextInt(27) + 24;
            }

            System.out.println("start=" + start + " end=" + end);
            for (int i = start, j = end; i < j; i++, j--) {
                // swap
                String temp = deck[i];
                deck[i] = deck[j];
                deck[j] = temp;
            }
        }
    }

    public static void loadDeck() {
        for (int i = 0, k = 2; i < deck.length; i++) {
            if (i < 13) {
                if (k == 11) {
                    deck[i] = "SJ";
                    k++;
                } else if (k == 12) {
                    deck[i] = "SQ";
                    k++;
                } else if (k == 13) {
                    deck[i] = "SK";
                    k++;
                } else if (k == 14) {
                    deck[i] = "SA";
                    k = 2;
                } else {
                    deck[i] = "S" + k++;
                }
            } else if (i > 12 && i < 26) {
                if (k == 11) {
                    deck[i] = "HJ";
                    k++;
                } else if (k == 12) {
                    deck[i] = "HQ";
                    k++;
                } else if (k == 13) {
                    deck[i] = "HK";
                    k++;
                } else if (k == 14) {
                    deck[i] = "HA";
                    k = 2;
                } else {
                    deck[i] = "H" + k++;
                }
            } else if (i > 25 && i < 39) {
                if (k == 11) {
                    deck[i] = "DJ";
                    k++;
                } else if (k == 12) {
                    deck[i] = "DQ";
                    k++;
                } else if (k == 13) {
                    deck[i] = "DK";
                    k++;
                } else if (k == 14) {
                    deck[i] = "DA";
                    k = 2;
                } else {
                    deck[i] = "D" + k++;
                }
            } else if (i > 38 && i < 52) {
                if (k == 11) {
                    deck[i] = "FJ";
                    k++;
                } else if (k == 12) {
                    deck[i] = "FQ";
                    k++;
                } else if (k == 13) {
                    deck[i] = "FK";
                    k++;
                } else if (k == 14) {
                    deck[i] = "FA";
                    k = 2;
                } else {
                    deck[i] = "F" + k++;
                }
            }
        }
    }

    public String pickUniqueCard() {
        // pick an index between 1 and 51
        int index = (int) (Math.random() * 51) + 1;
        while (deck[index] == null) {
            // draw a new card since that card is not in deck
            index = (int) (Math.random() * 51) + 1;
        }
        String card = deck[index];
        deck[index] = null;// this card cannot be alloted again
        return card;
    }

    public void draw3Cards() {
        // pick an index between 1 and 51

        // int index = (int) (Math.random() * 51) + 1;

        // this.card1 = deck[index];
        // deck[index] = null;// this card cannot be alloted again
        // index = (int) (Math.random() * 51) + 1;
        // this.card2 = deck[index];
        // deck[index] = null;// this card cannot be alloted again
        // index = (int) (Math.random() * 51) + 1;
        // this.card3 = deck[index];
        // deck[index] = null;// this card cannot be alloted again
        this.card1 = pickUniqueCard();
        this.card2 = pickUniqueCard();
        this.card3 = pickUniqueCard();
        this.showCards();
        int totalValue = this.computeValue();
        System.out.println("TotalValue:" + totalValue);
    }

    public int computeValue() {
        int totalValue = 0;
        char last = this.card1.charAt(this.card1.length() - 1);
        int digit = switch (last) {
            case '0' -> 10;
            case 'J' -> 11;
            case 'Q' -> 12;
            case 'K' -> 13;
            case 'A' -> 14;
            default -> Character.getNumericValue(last);
        };
        // System.out.println(digit);
        totalValue += digit;
        last = this.card2.charAt(this.card2.length() - 1);
        digit = switch (last) {
            case '0' -> 10;
            case 'J' -> 11;
            case 'Q' -> 12;
            case 'K' -> 13;
            case 'A' -> 14;
            default -> Character.getNumericValue(last);
        };
        // System.out.println(digit);
        totalValue += digit;
        last = this.card3.charAt(this.card3.length() - 1);
        digit = switch (last) {
            case '0' -> 10;
            case 'J' -> 11;
            case 'Q' -> 12;
            case 'K' -> 13;
            case 'A' -> 14;
            default -> Character.getNumericValue(last);
        };
        // System.out.println(digit);
        totalValue += digit;
        // System.out.println("TotalValue:" + totalValue);
        return totalValue;
    }

    public void showCards() {
        System.out.println("Player:" + this.playerName + " has ");
        System.out.print(this.card1 + "," + this.card2 + " & " + this.card3 + "\n");
    }

    public static void showDeck() {
        for (int i = 0; i < deck.length; i++) {
            System.out.print(deck[i] + " ");
            if ((i + 1) % 13 == 0) {
                System.out.println("");
            }
        }
    }

}
