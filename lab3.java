import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * ІО-36 Гарбузюк М.В. 
 * Варіант:
 * C11 = 3603 % 11 = 6
 */

class SportsEquipment {
    private String type;    // Тип
    private String brand;   // Виробник
    private double price;   // Ціна (для сортування за зростанням)
    private double weight;  // Вага (для сортування за спаданням)
    private boolean inStock; // Наявність

    /**
     * Конструктор для ініціалізації об'єкта.
     */
    public SportsEquipment(String type, String brand, double price, double weight, boolean inStock) {
        this.type = type;
        this.brand = brand;
        this.price = price;
        this.weight = weight;
        this.inStock = inStock;
    }

    public double getPrice() { return price; }
    public double getWeight() { return weight; }

    @Override
    public String toString() {
        return String.format("Item{type='%s', brand='%s', price=%.2f, weight=%.2f}",
                type, brand, price, weight);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SportsEquipment that = (SportsEquipment) o;
        return Double.compare(that.price, price) == 0 &&
                Double.compare(that.weight, weight) == 0 &&
                inStock == that.inStock &&
                Objects.equals(type, that.type) &&
                Objects.equals(brand, that.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, brand, price, weight, inStock);
    }
}

public class lab3 {

    public static void main(String[] args) {
        // 1. Створення масиву об'єктів
        SportsEquipment[] equipment = {
            new SportsEquipment("Dumbbell", "Rogue", 50.0, 10.0, true),
            new SportsEquipment("Ball", "Adidas", 30.0, 0.45, true),
            new SportsEquipment("Ball", "Nike", 30.0, 0.42, true), // Ціна рівна, вага менша
            new SportsEquipment("Treadmill", "Technogym", 1200.0, 100.0, false),
            new SportsEquipment("Mat", "YogaPro", 25.0, 0.8, true)
        };

        System.out.println("--- Original Array ---");
        printArray(equipment);

        // 2. Сортування: Ціна (зростання) -> Вага (спадання)
        Arrays.sort(equipment, Comparator
                .comparingDouble(SportsEquipment::getPrice) // 1 пріоритет: ціна up
                .thenComparing(Comparator.comparingDouble(SportsEquipment::getWeight).reversed()) // 2 пріоритет: вага down
        );

        System.out.println("\n--- Sorted Array (Price ASC, Weight DESC) ---");
        printArray(equipment);

        // 3. Пошук ідентичного об'єкта
        SportsEquipment target = new SportsEquipment("Ball", "Nike", 30.0, 0.42, true);
        System.out.println("\n--- Searching for: " + target + " ---");

        boolean found = false;
        for (SportsEquipment item : equipment) {
            if (item.equals(target)) {
                System.out.println("Found identical object: " + item);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Object not found.");
        }
    }

    private static void printArray(SportsEquipment[] array) {
        for (SportsEquipment item : array) {
            System.out.println(item);
        }
    }
}