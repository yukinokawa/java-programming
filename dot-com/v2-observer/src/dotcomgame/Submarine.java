package dotcomgame;

public class Submarine extends DotCom{
    private boolean underwater = false;

    public int size(){ return 3; }

    @Override
    public String checkYourself(String userInput) {
        String result = "miss";
        int index = locationCells.indexOf(userInput);

        if (!underwater) {
            if (index >= 0) {
                locationCells.remove(index);
                underwater = true;
                if (locationCells.isEmpty()) {
                    result = "kill";
                    System.out.println("You sunk " + this.getName() + " : ( ");
                } else
                    result = "hit";
                this.notifyObservers(); // 수정: 맞았을 때 남은 칸과 손상률이 출력되도록 추가
            }
        }
        else {
            if(index<0)
                underwater = false;
        }
        return result;
    }
}
