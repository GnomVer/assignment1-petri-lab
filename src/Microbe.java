
public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive = true;

    public Microbe(String name, String species, int energy, double size) {
        if (name == null || name.isBlank()) {
            this.name = "microbe";
        } else {
            this.name = name;
        }

        if (species == null || species.isBlank()) {
            this.species = "unknown";
        } else {
            this.species = species;
        }

        if (energy < 0 || energy > 100) {
            this.energy = 50;
        } else {
            this.energy = energy;
        }

        if (Double.isNaN(size) || size < 0.5 || size > 10.0) {
            this.size = 1.0;
        } else {
            this.size = size;
        }

        this.generation = 1;
        this.alive = true;
    }

    public Microbe(String name, String species)
    {
        this(name, species, 50, 1.0);
    }

    public boolean setName(String name)
    {
        if (name == null || name.isBlank())
            return false;
        this.name = name;
        return true;
    }

    public boolean setSize(double size)
    {
        if (size < 0.5 || size > 10 || Double.isNaN(size))
            return false;
        this.size = size;
        return true;
    }

    public boolean eat(int food)
    {
        if ((!isAlive()) || food <= 0)
            return false;

        if(food > 100-(getEnergy()))
        {
            energy = 100;
        }
        else
            energy += food;
        return true;
    }

    public int metabolism()
    {
        return (int) Math.ceil(getSize() * 3);
    }

    public void live()
    {

        if (!alive)
            return;

        energy -= metabolism();
        if (energy <= 0)
        {
            energy = 0;
            alive = false;
        }
    }

    public boolean canDivide()
    {
        return (alive && getEnergy() >= 80);
    }

    public Microbe divide()
    {
        if (!canDivide())
            return null;
        energy /= 2;

        int nextGen = getGeneration() + 1;
        String daughterName = name + " -g " + nextGen;

        Microbe daughter = new Microbe(daughterName, getSpecies(), getEnergy(), getSize());
        daughter.generation = nextGen;
        return daughter;
    }

    @Override
    public String toString()
    {
        return "name " + getName() + " species " + getSpecies() + " generation " + getGeneration() + " energy " + getEnergy() + " size " + getSize() + (isAlive() ? "alive" : "dead");
    }

    String getName()
    {
       return name;
    }
    String getSpecies()
    {
        return species;
    }
    int getEnergy()
    {
        return energy;
    }
    double getSize()
    {
        return size;
    }
    int getGeneration()
    {
        return generation;
    }
    boolean isAlive()
    {
        return alive;
    }

}
