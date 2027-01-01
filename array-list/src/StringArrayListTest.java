public class StringArrayListTest {

    public static void main(String[] args) {
        StringArrayList list = new StringArrayList();

        list.add("1");
        list.add("2");
        list.add("3");
        list.add("4");
        list.add("5");
        System.out.println("get() TEST: " + list.get(3));

        list.add("6");
        list.add("7");
        list.println();

        list.insert(0, "0");
        list.insert(5, "55");
        list.println();

        list.remove(3);
        list.println();

        list.set(3, "33");
        list.println();

        list.add("8");
        list.println();

        if(list.contains("8")){
            int tempIndex = list.indexOf("8");
            list.set(tempIndex, "9");
        }

        list.println();
    }
}
