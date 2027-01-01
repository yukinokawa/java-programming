package linkedlist;

public class LinkedList {

    private Node mData = null;
    private int mSize = 0;

    public boolean insert(int key, double value){
        Node newnode = new Node();
        newnode.setKey(key);
        newnode.setValue(value);

        if(mData != null){
            Node lastnode = mData;

            for(; lastnode.getNext() != null ; lastnode = lastnode.getNext()) {
                if (lastnode.getKey() == key)
                    return false;
            }
            if(lastnode.getKey() == key)
                return false;

            lastnode.setNext(newnode);
        }
        else{
            mData = newnode;
        }

        mSize++;
        return true;
    }

    public void print(){
        System.out.println("List: " + mSize + " elements");
        for(Node node = mData ; node != null ; node = node.getNext()){
            System.out.println("     (" + node.getKey() + "," + node.getValue() + ")");
        }
    }

    public boolean delete(int key) {

        if (mData == null)
            return false;

        if (mData.getKey() == key) {
            mData = mData.getNext();
            mSize--;
            return true;
        }

        Node prevnode = mData;
        Node currentnode = mData.getNext();

        while (currentnode != null) {
            if (currentnode.getKey() == key) {
                prevnode.setNext(currentnode.getNext());
                mSize--;
                return true;
            }
            prevnode = currentnode;
            currentnode = currentnode.getNext();
        }
        return false;
    }
}