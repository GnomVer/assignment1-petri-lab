package com.amirproject;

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
        if (m == null || getCapacity() >= 100)
            return false;
        slots[getCount()] = m;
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
        for (Microbe s : slots)
            s.eat(portion);
    }

    public int tick()
    {
        tickNumber++;
        int before = count;

        int added = 0;


        for (int i = 0; i < before; i++)
        {
            slots[i].live();

            Microbe daugther = slots[i].divide();

            if (daugther != null)
            {
                if(add(daugther))
                    added++;
            }
        }
        return added;
    }

    public int countAlive()
    {
        int aliveCount = 0;

        for (Microbe s : slots)
        {
            if (s.isAlive())
                aliveCount++;
        }

        return aliveCount;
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
