package il.ac.tau.cs.software1.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListenerCollection<T> implements Iterable<T> {
    private Class<T> cls;
    private List<T> lst = new ArrayList<T>();

    public ListenerCollection(Class<T> cls, Iterable<?> initialObjects) {
        this.cls = cls;
        for (Object obj : initialObjects) {
            this.add(obj);
        }
    }

    @SuppressWarnings("unchecked")
    public void add(Object obj) {
        if (this.cls.isInstance(obj)) {
            this.lst.add((T) obj);
        }
    }

    public int size() {
        return this.lst.size();
    }

    @Override
    public Iterator<T> iterator() {
        return this.lst.iterator();
    }
}
