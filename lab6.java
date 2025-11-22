import java.util.*;

/**
 * ІО-36 Гарбузюк М.В. 
 * Варіант:
 * C2 = 3603 % 2 = 1
 * C3 = 3603 % 3 = 0
 */

abstract class ElectricalAppliance {
    private String name;
    private double power;
    private double emission;

    public ElectricalAppliance(String name, double power, double emission) {
        this.name = name;
        this.power = power;
        this.emission = emission;        
    }

    public String getName() { return name; }
    public double getPower() { return power; }

    @Override
    public String toString() {
        return String.format("Appliance{name='%s', power=%.1f, emission=%.1f}", name, power, emission);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ElectricalAppliance that = (ElectricalAppliance) o;
        return Double.compare(that.power, power) == 0 && 
               Double.compare(that.emission, emission) == 0 &&
               Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, power, emission);
    }
}

class KitchenAppliance extends ElectricalAppliance {
    public KitchenAppliance(String name, double power, double emission) { 
        super(name, power, emission); 
    }
}

class ApplianceSet<E extends ElectricalAppliance> implements Set<E> {
    private static final int INITIAL_CAPACITY = 15;
    private static final double GROWTH_FACTOR = 1.3;

    private Object[] elements;
    private int size;

    // 1. Порожній конструктор.
    public ApplianceSet() {
        this.elements = new Object[INITIAL_CAPACITY];
        this.size = 0;
        System.out.println("Log: Empty set created. Capacity: " + INITIAL_CAPACITY);
    }

    // 2. Конструктор з одним елементом.
    public ApplianceSet(E item) {
        this();
        add(item);
        System.out.println("Log: Set created with single item.");
    }

    // 3. Конструктор зі стандартної колекції.
    public ApplianceSet(Collection<? extends E> collection) {
        this();
        addAll(collection);
        System.out.println("Log: Set created from collection. Size: " + size);
    }


    //Збільшення розміру масиву на 30%.
    private void resize() {
        int oldCapacity = elements.length;
        int newCapacity = (int) (oldCapacity * GROWTH_FACTOR);
        if (newCapacity <= oldCapacity) {
            newCapacity = oldCapacity + 1;
        }
        elements = Arrays.copyOf(elements, newCapacity);
        System.out.println("Log: Resized array. New capacity: " + newCapacity);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    private int indexOf(Object o) {
        if (o == null) {
            for (int i = 0; i < size; i++)
                if (elements[i] == null) return i;
        } else {
            for (int i = 0; i < size; i++)
                if (o.equals(elements[i])) return i;
        }
        return -1;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < size;
            }

            @SuppressWarnings("unchecked")
            @Override
            public E next() {
                if (index >= size) throw new NoSuchElementException();
                return (E) elements[index++];
            }
        };
    }

    @Override
    public Object[] toArray() {
        return Arrays.copyOf(elements, size);
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T[] toArray(T[] a) {
        if (a.length < size)
            return (T[]) Arrays.copyOf(elements, size, a.getClass());
        System.arraycopy(elements, 0, a, 0, size);
        if (a.length > size)
            a[size] = null;
        return a;
    }

    @Override
    public boolean add(E e) {
        if (contains(e)) {
            return false;
        }
        if (size == elements.length) {
            resize();
        }
        elements[size++] = e;
        return true;
    }

    @Override
    public boolean remove(Object o) {
        int index = indexOf(o);
        if (index >= 0) {
            int numMoved = size - index - 1;
            if (numMoved > 0)
                System.arraycopy(elements, index + 1, elements, index, numMoved);
            elements[--size] = null; 
            return true;
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object e : c)
            if (!contains(e))
                return false;
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c)
            if (add(e))
                modified = true;
        return modified;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        for (int i = 0; i < size; i++) {
            if (!c.contains(elements[i])) {
                remove(elements[i]);
                i--; // Коригуємо індекс після видалення
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        for (Object e : c) {
            while (contains(e)) {
                remove(e);
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++)
            elements[i] = null;
        size = 0;
        System.out.println("Log: Set cleared.");
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ApplianceSet{");
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("}");
        return sb.toString();
    }
}

public class lab6 {
public static void main(String[] args) {
        System.out.println("--- Lab 6 Start ---");

        // 1. Тест порожнього конструктора
        ApplianceSet<ElectricalAppliance> set1 = new ApplianceSet<>();
        
        // Додаємо елементи (початкова ємність 15).
        // Передаємо 3 параметри: Name, Power, Emission (0.0 як заглушка)
        System.out.println("\n--- Filling Set 1 ---");
        for (int i = 0; i < 16; i++) {
            set1.add(new KitchenAppliance("Item" + i, 100 + i, 0.0));
        }
        System.out.println("Set 1 Size: " + set1.size());

        // 2. Тест унікальності
        System.out.println("\n--- Testing Uniqueness ---");
        KitchenAppliance kettle = new KitchenAppliance("Kettle", 2000, 10.0);
        boolean added1 = set1.add(kettle);
        // Створюємо ідентичний об'єкт 
        boolean added2 = set1.add(new KitchenAppliance("Kettle", 2000, 10.0));
        
        System.out.println("Added first time: " + added1);
        System.out.println("Added duplicate: " + added2);

        // 3. Тест конструктора з одним об'єктом
        System.out.println("\n--- Testing Single Item Constructor ---");
        ApplianceSet<ElectricalAppliance> set2 = new ApplianceSet<>(
            new KitchenAppliance("Toaster", 500, 5.0)
        );
        System.out.println(set2);

        // 4. Тест конструктора з колекції
        System.out.println("\n--- Testing Collection Constructor ---");
        List<ElectricalAppliance> list = new ArrayList<>();
        list.add(new KitchenAppliance("Mixer", 300, 15.0));
        list.add(new KitchenAppliance("Mixer", 300, 15.0));
        list.add(new KitchenAppliance("Oven", 1500, 50.0));

        ApplianceSet<ElectricalAppliance> set3 = new ApplianceSet<>(list);
        System.out.println("List size: " + list.size());
        System.out.println("Set size (after filtering): " + set3.size());
        System.out.println(set3);
        
        System.out.println("--- Lab 6 Finish ---");
    }
}