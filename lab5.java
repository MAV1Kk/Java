import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * ІО-36 Гарбузюк М.В. 
 * Варіант:
 * C13 = 3603 % 13 = 2
 */

class InvalidRangeException extends Exception {
    public InvalidRangeException(String message) {
        super(message);
    }
}

// Абстрактний базовий клас "Електроприлад".
abstract class ElectricalAppliance {
    private String name;
    private double powerWatts; // Потужність
    private double emEmission; // Електромагнітне випромінювання
    private boolean isPluggedIn; // Стан підключення до мережі

    public ElectricalAppliance(String name, double powerWatts, double emEmission) {
        this.name = name;
        this.powerWatts = powerWatts;
        this.emEmission = emEmission;
        this.isPluggedIn = false;
    }

    public void plugIn() {
        isPluggedIn = true;
        System.out.println("Log: " + name + " is plugged in.");
    }

    public void unplug() {
        isPluggedIn = false;
        System.out.println("Log: " + name + " is unplugged.");
    }

    public boolean isPluggedIn() {
        return isPluggedIn;
    }

    public double getPowerWatts() {
        return powerWatts;
    }

    public double getEmEmission() {
        return emEmission;
    }

    @Override
    public String toString() {
        return String.format("Appliance{name='%s', power=%.1f W, emission=%.1f units, plugged=%b}",
                name, powerWatts, emEmission, isPluggedIn);
    }
}

//Клас-нащадок: Кухонна техніка.
class KitchenAppliance extends ElectricalAppliance {
    public KitchenAppliance(String name, double powerWatts, double emEmission) {
        super(name, powerWatts, emEmission);
    }
}

//Клас-нащадок: Аудіо/Відео техніка.
class MediaAppliance extends ElectricalAppliance {
    public MediaAppliance(String name, double powerWatts, double emEmission) {
        super(name, powerWatts, emEmission);
    }
}

//Клас-нащадок: Кліматична техніка.
class ClimateAppliance extends ElectricalAppliance {
    public ClimateAppliance(String name, double powerWatts, double emEmission) {
        super(name, powerWatts, emEmission);
    }
}

//Клас для управління набором приладів.
class Apartment {
    private List<ElectricalAppliance> appliances = new ArrayList<>();

    public void addAppliance(ElectricalAppliance appliance) {
        appliances.add(appliance);
    }

    //Підрахунок загальної потужності лише увімкнених приладів.
    public double calculateTotalPower() {
        double total = 0;
        for (ElectricalAppliance app : appliances) {
            if (app.isPluggedIn()) {
                total += app.getPowerWatts();
            }
        }
        return total;
    }

    //Сортування за потужністю (зростання).
    public void sortByPower() {
        Collections.sort(appliances, Comparator.comparingDouble(ElectricalAppliance::getPowerWatts));
        System.out.println("Log: Appliances sorted by power.");
    }

    //Пошук приладів за діапазоном випромінювання.
    public List<ElectricalAppliance> findByEmissionRange(double min, double max) throws InvalidRangeException {
        if (min > max || min < 0) {
            throw new InvalidRangeException("Invalid range: min > max or negative values.");
        }
        
        List<ElectricalAppliance> result = new ArrayList<>();
        for (ElectricalAppliance app : appliances) {
            if (app.getEmEmission() >= min && app.getEmEmission() <= max) {
                result.add(app);
            }
        }
        return result;
    }

    public void printAll() {
        for (ElectricalAppliance app : appliances) {
            System.out.println(app);
        }
    }
}

public class lab5 {
    public static void main(String[] args) {
        System.out.println("Starting Lab 5...");
        Apartment myApartment = new Apartment();

        // 1. Створення та додавання приладів
        myApartment.addAppliance(new KitchenAppliance("Microwave", 1200.0, 50.0));
        myApartment.addAppliance(new KitchenAppliance("Kettle", 2000.0, 10.0));
        myApartment.addAppliance(new MediaAppliance("TV", 150.0, 25.0));
        myApartment.addAppliance(new MediaAppliance("Router", 15.0, 80.0));
        myApartment.addAppliance(new ClimateAppliance("Heater", 1500.0, 15.0));

        System.out.println("\n--- Initial List ---");
        myApartment.printAll();

        // 2. Увімкнення деяких приладів
        try {
            List<ElectricalAppliance> list = myApartment.findByEmissionRange(0, 1000); // Отримати всі, щоб увімкнути
            if (!list.isEmpty()) {
                list.get(1).plugIn(); // Kettle
                list.get(2).plugIn(); // TV
            }
        } catch (Exception e) {
        }

        // 3. Підрахунок потужності
        double totalPower = myApartment.calculateTotalPower();
        System.out.println("\nTotal power consumption (plugged only): " + totalPower + " W");

        // 4. Сортування за потужністю
        myApartment.sortByPower();
        System.out.println("\n--- Sorted by Power ---");
        myApartment.printAll();

        // 5. Пошук за діапазоном випромінювання
        System.out.println("\n--- Finding appliances with emission 20-60 ---");
        try {
            List<ElectricalAppliance> found = myApartment.findByEmissionRange(20.0, 60.0);
            if (found.isEmpty()) {
                System.out.println("Log: No appliances found in range.");
            } else {
                for (ElectricalAppliance app : found) {
                    System.out.println("Found: " + app);
                }
            }
            System.out.println("Log: Testing exception...");
            myApartment.findByEmissionRange(100, 50);

        } catch (InvalidRangeException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Critical Error: " + e.getMessage());
        }
    }
}