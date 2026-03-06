package classesandobjects;

/*
        // TeenPati.showDeck();
        // TeenPati.shuffle(10);
        //  
*/
public class TestTeenPati {
    public static void main(String[] args) {
        TeenPati.loadDeck();
        TeenPati.showDeck();
        TeenPati.shuffle(3);
        TeenPati.showDeck();

        TeenPati player1 = new TeenPati();
        player1.playerName = "Raj";
        player1.draw3Cards();
        TeenPati player2 = new TeenPati();
        player2.playerName = "Amir";
        player2.draw3Cards();

        player1.showCards();
        player2.showCards();

        TeenPati.showDeck();
        if (player1.computeValue() == player2.computeValue()) {
            System.out.println(player1.playerName + " and " + player2.playerName +
                    " have the same score.");
        } else if (player1.computeValue() > player2.computeValue()) {
            System.out.println(player1.playerName + " WINS!!! with a score of " +
                    player1.computeValue() + " to "
                    + player2.computeValue());
        } else {
            System.out.println(player2.playerName + " WINS!!! with a score of " +
                    player2.computeValue() + " to "
                    + player1.computeValue());
        }
    }
}
