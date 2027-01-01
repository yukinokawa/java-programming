import java.util.Objects;

public class StringArrayList {

    private String[] data = new String[8];
    private int size = 0; // 수정: 외부에서 값을 바꾸지 못하도록 private 추가

    private void capacity(int min){
        if(min > data.length){
            int newCap = Math.max(data.length*2, min);
            String[] newArr = new String[newCap];
            System.arraycopy(data, 0, newArr, 0, size);
            data = newArr;
        }
    }

    public void add(String val) {
        capacity(size + 1);
        data[size] = val;
        size++;
    }

    public boolean insert(int index, String val){
        if(index < 0 || index > size)
            return false;

        capacity(size+1);

        if (size - index > 0) {
            System.arraycopy(data, index, data, index + 1, size - index);
        }
        data[index] = val;
        size++;
        return true;
    }

    public boolean remove(int index){
        if(index < 0 || index >= size)
            return false;

        if(size - index - 1 > 0){
            System.arraycopy(data, index+1, data, index, size - index - 1);
        }
        data[--size] = null;
        return true;
    }

    public String get(int index){
        if(index >= 0 && index < size){
            return data[index];
        }
        return null;
    }

    public boolean set(int index, String val){
        if(index >= 0 && index < size){
            data[index] = val;
            return true;
        }
        return false;
    }

    public boolean contains(String val){
        return (indexOf(val) >= 0);
    }

    public int indexOf(String val){
        for(int i = 0; i < size; i++){
            if(Objects.equals(data[i], val)) // 수정: null을 저장해도 NullPointerException이 발생하지 않도록 변경
                return i;
        }
        return -1;
    }

    public int size(){
        return size;
    }

    public void println(){
        for(int i = 0; i < size; i++){
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}
