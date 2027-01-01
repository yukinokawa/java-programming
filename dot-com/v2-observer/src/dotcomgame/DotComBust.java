package dotcomgame;

import dotcomobservers.DamageRate;
import dotcomobservers.SurvivingCells;
import java.util.*;

public class DotComBust {
    private GameHelper helper = new GameHelper();
    private ArrayList<DotCom> dotComsList = new ArrayList<DotCom>();
    private int numOfGuesses = 0;

    public void setUpGame(){
        ShortDotCom one = new ShortDotCom();
        one.setName("Pets.com");
        LongDotCom two = new LongDotCom();
        two.setName("eToys.com");
        HeavyDotCom three = new HeavyDotCom();
        three.setName("Go2.com");
        // 수정: 주석 처리했던 Submarine을 게임에 다시 추가
        Submarine four = new Submarine();
        four.setName("Dolphin.com");

        one.attach(new SurvivingCells(one));
        two.attach(new SurvivingCells(two));
        three.attach(new SurvivingCells(three));
        four.attach(new SurvivingCells(four)); // 수정: Submarine에도 observer 등록

        one.attach(new DamageRate(one));
        two.attach(new DamageRate(two));
        three.attach(new DamageRate(three));
        four.attach(new DamageRate(four)); // 수정: Submarine에도 observer 등록

        dotComsList.add(one);
        dotComsList.add(two);
        dotComsList.add(three);
        dotComsList.add(four);

        ArrayList<String> newLocation;
        newLocation = helper.placeDotCom(one.size());
        one.setLocationCells(newLocation);
        newLocation = helper.placeDotCom(two.size());
        two.setLocationCells(newLocation);
        newLocation = helper.placeDotCom(three.size());
        three.setLocationCells(newLocation);
        newLocation = helper.placeDotCom(four.size());
        four.setLocationCells(newLocation);
    }

    public void startPlaying(){
        while(!dotComsList.isEmpty()){
            String userGuess = helper.getUserInputRandom("Enter a guess");
            this.checkUserGuess(userGuess);
        }
        this.finishGame();
    }

    private void checkUserGuess(String userGuess){
        numOfGuesses++;
        String result = "";

        for(int i = 0; i < dotComsList.size(); i++){
            result = dotComsList.get(i).checkYourself(userGuess);
            if(result.equals("hit")){
                result += " " + dotComsList.get(i).getName();
                break;
            }
            else if(result.equals("kill")){
                result += " " + dotComsList.get(i).getName();
                dotComsList.remove(i);
                break;
            }
        }
        if(!(result.equals("miss"))){
            System.out.println(result);
        }
    }

    private void finishGame(){
        System.out.println("All Dot Coms are dead!");
        if(numOfGuesses <= 18)
            System.out.println("It only took you " + numOfGuesses + " guesses.");
        else
            System.out.println("Took you long enough. " + numOfGuesses + " guesses.");
    }
}