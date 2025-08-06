package util;

import model.Identifiable;

import java.util.Random;

public class Tools {
    private final int USER_PREFIX =10;
    private final int ROUTE_PREFIX =15;
    private final int BUS_PREFIX =90;

    private final Random r=new Random();

    private static Tools algorithms = null;
    private Tools() {
    }

    public static Tools getInstance() {
        if (algorithms == null) {
            algorithms = new Tools();
        }
        return algorithms;
    }

    public void bubbleSort(Identifiable[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (array[j].getID() > array[j + 1].getID()) {
                    Identifiable temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
    }

    public Identifiable binarySearch(int id, Identifiable[] array) {
        if (array == null || array.length == 0) return null;
        return binarySearchRecursive(id, array, 0, array.length - 1);
    }

    private Identifiable binarySearchRecursive(int id, Identifiable[] array, int low, int high) {
        if (low > high) return null;
        int mid = low + (high - low) / 2;

        if (array[mid].getID() == id) {return  array[mid];}
        else if (array[mid].getID() < id)
            return binarySearchRecursive(id, array, mid + 1, high);
        else
            return binarySearchRecursive(id, array, low, mid - 1);

    }


    public int idGenerator(String str){
        int random;
        int add = 0;
        if (str.equals("USER"))
            add = USER_PREFIX;
        else if (str.equals("BUS"))
            add = BUS_PREFIX;
        else if (str.equals("ROUTE"))
            add = ROUTE_PREFIX;
        do {
            random = r.nextInt(9999);
            random += 10000 * add;
        } while (!isUnique(str, random));
        return random;
    }

    public boolean isUnique(String str, int num){
        Config config = Config.getInstance();
        if (str.equals("USER") && binarySearch(num,config.getUsers()) == null)
            return true;
        else if (str.equals("Bus") && binarySearch(num,config.getBuses()) == null)
            return true;
        else if (str.equals("ROUTE") && binarySearch(num,config.getRoutes())==null)
            return true;
        else if (str.equals("STOP") && binarySearch(num, config.getStops())==null)
            return true;
        return false;
    }
}
