
public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count = 0;
    private int tickNumber = 0;

    public PetriDish(String label, int capacity)
    {
        this.label = (label == null || label.isBlank() ? "dish" : label);
        int newCapacity = (capacity < 1 || capacity > 100 ? 10 : capacity);
        this.slots = new Microbe[newCapacity];
    }

    public boolean add(Microbe m)
    {
        if (m == null || count >= getCapacity()) {
            return false;
        }
        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index)
    {
        if (index >= 0 && index < count)
            return slots[index];
        return null;
    }

    public void feedAll(int portion)
    {
        for (int i = 0; i < count; i++)
            slots[i].eat(portion);
    }

    public int tick()
    {
        tickNumber++;
        int before = count;

        int added = 0;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();

            if (daughter != null && add(daughter)) {
                added++;
            }
        }
        return added;
    }

    public int countAlive()
    {
        int aliveCount = 0;

        for (int i = 0; i < count; i++)
        {
            if (slots[i].isAlive())
                aliveCount++;
        }

        return aliveCount;
    }

    public Microbe strongest()
    {
        Microbe strongestOne = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (strongestOne == null || slots[i].getEnergy() > strongestOne.getEnergy()) {
                    strongestOne = slots[i];
                }
            }
        }
        return strongestOne;
    }

    public double averageEnergy()
    {
        int sum = 0;
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum += slots[i].getEnergy();
                aliveCount++;
            }
        }
        if (aliveCount == 0) {
            return 0.0;
        }
        return (double) sum / aliveCount;
    }

    public int removeDead()
    {
        int liveIndex = 0;

        for(int i = 0; i < count; i++)
        {
            if (slots[i].isAlive())
            {
                slots[liveIndex] = slots[i];
                liveIndex++;
            }
        }

        int removed = count - liveIndex;

        for (int i = liveIndex; i < count; i++)
            slots[i] = null;

        count = liveIndex;
        return removed;
    }

    public void printReport()
    {
        System.out.println(label + " | tick " + tickNumber + " | " + countAlive()
                + " alive / " + count + " in dish (capacity " + getCapacity() + ")");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + slots[i]);
        }
    }

    @Override
    public String toString() {
        return label + ": " + count + "/" + getCapacity() + " microbes, " + countAlive() + " alive, avg energy " + String.format("%.1f", averageEnergy());
    }



    public String getLabel()
    {
        return label;
    }
    public int getCount()
    {
        return count;
    }
    public int getTickNumber()
    {
        return tickNumber;
    }
    public int getCapacity()
    {
        return slots.length;
    }

}
