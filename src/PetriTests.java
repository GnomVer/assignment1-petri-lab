
public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        normalCases();
        boundaryCases();
        invalidCases();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }

    private static void normalCases() {
        Microbe m = new Microbe("Bob", "E.coli", 90, 1.5);
        check("metabolism of size 1.5 is 5", m.metabolism() == 5);
        Microbe d = m.divide();
        check("divide halves parent energy", m.getEnergy() == 45);
        check("daughter has name, generation, energy",
                d.getName().equals("Bob-g2") && d.getGeneration() == 2 && d.getEnergy() == 45);

        PetriDish dish = new PetriDish("A", 5);
        dish.add(new Microbe("a", "x", 90, 1.0));
        check("tick returns number of daughters", dish.tick() == 1);
        check("daughter does not live in its first tick", dish.get(1).getEnergy() == 43);
    }

    private static void boundaryCases() {
        check("energy 0 is valid and alive",
                new Microbe("a", "x", 0, 1.0).isAlive() && new Microbe("a", "x", 0, 1.0).getEnergy() == 0);
        check("size 0.5 and 10.0 are accepted",
                new Microbe("a", "x", 50, 0.5).getSize() == 0.5
                        && new Microbe("a", "x", 50, 10.0).getSize() == 10.0);
        check("energy 79 cannot divide", !new Microbe("a", "x", 79, 1.0).canDivide());
        check("energy 80 can divide", new Microbe("a", "x", 80, 1.0).canDivide());

        Microbe full = new Microbe("a", "x", 90, 1.0);
        full.eat(Integer.MAX_VALUE);
        check("huge food caps energy at 100", full.getEnergy() == 100);

        Microbe weak = new Microbe("a", "x", 3, 1.0);
        weak.live();
        check("energy exactly 0 after live means dead", !weak.isAlive() && weak.getEnergy() == 0);

        PetriDish one = new PetriDish("one", 1);
        Microbe parent = new Microbe("p", "x", 100, 1.0);
        one.add(parent);
        check("full dish loses daughter, parent still pays",
                one.tick() == 0 && one.getCount() == 1 && parent.getEnergy() == 48);
    }

    private static void invalidCases() {
        Microbe m = new Microbe("", null, 500, -3);
        check("blank name and null species get defaults",
                m.getName().equals("microbe") && m.getSpecies().equals("unknown"));
        check("bad energy and size get defaults", m.getEnergy() == 50 && m.getSize() == 1.0);
        check("NaN size is rejected", !m.setSize(Double.NaN) && m.getSize() == 1.0);
        check("blank name is rejected", !m.setName("   ") && m.getName().equals("microbe"));
        check("negative food is rejected", !m.eat(-5) && m.getEnergy() == 50);
        check("capacity 101 becomes 10", new PetriDish(" ", 101).getCapacity() == 10);

        PetriDish dish = new PetriDish(null, 3);
        check("null microbe is rejected", !dish.add(null) && dish.getCount() == 0);
        check("bad index returns null", dish.get(-1) == null && dish.get(0) == null);
        check("empty dish: no strongest, average 0.0",
                dish.strongest() == null && dish.averageEnergy() == 0.0);

        dish.add(new Microbe("dies", "x", 1, 1.0));
        dish.add(new Microbe("lives", "x", 50, 1.0));
        dish.tick();
        check("removeDead leaves no gaps",
                dish.removeDead() == 1 && dish.getCount() == 1
                        && dish.get(0).getName().equals("lives") && dish.get(1) == null);
    }
}
