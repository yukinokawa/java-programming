package prac2;

public class GuessGame {
    private Player p1;
    private Player p2;

    public void startGame(Player a, Player b){
        p1 = a;
        p2 = b;

        p1.pickNumber();
        p2.pickNumber();

        boolean p1isRight = false;
        boolean p2isRight = false;

        while(!(p1isRight || p2isRight)){
            p2isRight = p1.askToGuess(p2);
            p1isRight = p2.askToGuess(p1);

            if(p2isRight){
                System.out.println(p2.getName() + " got it right.");
            }

            if(p1isRight){
                System.out.println(p1.getName() + " got it right.");
            }
        }
    }
}
