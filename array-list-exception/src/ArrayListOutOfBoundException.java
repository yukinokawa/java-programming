public class ArrayListOutOfBoundException extends Exception {
    private int index;

    public ArrayListOutOfBoundException(int idx) {
        super( "" + idx);
        this.index = idx;
    }

    public int getIndex(){
        return index;
    }
}