package com.amirproject;

public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber = 0;

    public PetriDish(String label, int capacity)
    {
        this.label = label;
        this.slots = new Microbe[capacity];
    }

    public boolean add(Microbe m)
    {
        if (m == null || getCapacity() >= 100)
            return false;
        slots[getCount()] = m;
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
