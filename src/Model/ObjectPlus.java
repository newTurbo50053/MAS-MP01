package Model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class ObjectPlus implements Serializable {

    private static Map<Class<? extends ObjectPlus>, List<ObjectPlus>>
            allExtents = new HashMap<>();

    public ObjectPlus(){
        Class<? extends ObjectPlus> theClass = this.getClass();

        allExtents.computeIfAbsent(theClass, k -> new ArrayList<>()).add(this);
    }
    public static void writeExtents(ObjectOutputStream stream) throws IOException {
        stream.writeObject(allExtents);
    }
    public static void readExtents(ObjectInputStream stream) throws IOException, ClassNotFoundException {
        allExtents = (HashMap) stream.readObject();
    }

    public static <T extends ObjectPlus> List<T> getExtent(Class<T> theClass) {
        if (allExtents.containsKey(theClass)) {
            return new ArrayList<>((List<T>) allExtents.get(theClass));
        }
        return new ArrayList<>();
    }

    public void delFromExtent() {
        Class<? extends ObjectPlus> theClass = this.getClass();
        if (allExtents.containsKey(theClass)) {
            allExtents.get(theClass).remove(this);
        }
    }

    public static void showExtent(Class<? extends ObjectPlus> theClass) {
        List<? extends ObjectPlus> extent = getExtent(theClass);
        System.out.println("Ekstensja klasy: " + theClass.getSimpleName());
        for (Object obj : extent) {
            System.out.println(obj);
        }
    }



}
