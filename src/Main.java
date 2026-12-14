
public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(invalid);
        dish.add(new Microbe("Amir", "E.coli", 75, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 85, 1.5));
        dish.add(new Microbe("Tiny", "B.subtilis", 60, 0.5));
        dish.add(new Microbe("Giant", "B.subtilis", 35, 6.0));
        dish.add(new Microbe("Luna", "E.coli", 55, 2.0));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t <= 2) {
                dish.feedAll(15);
            }
            int born = dish.tick();
            System.out.println("--- Tick " + t + " (daughters added: " + born + ") ---");
            dish.printReport();

            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Cleaned up dead microbes: " + removed);
            }
            System.out.println();
        }

        System.out.println("=== Final Summary ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
