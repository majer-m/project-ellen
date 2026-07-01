package sk.tuke.kpi.oop.game.items;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.ActorContainer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Backpack implements ActorContainer<Collectible> {

    private String name;
    private int capacity;
    private List<Collectible> inBackpack = new ArrayList<>();

    public Backpack(String name, int capacity){
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    @Override
    public @NotNull List<Collectible> getContent() {
        return List.copyOf(inBackpack);
    }

    @NotNull
    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return inBackpack.size();
    }

    @Override
    public void add(@NotNull Collectible actor) {
        if(getSize() < getCapacity()){
            inBackpack.add(actor);
        }
        else {
            throw new IllegalStateException(getName()+" is full");
        }
    }

    @Override
    public void remove(@NotNull Collectible actor) {
        if(inBackpack != null) {
            inBackpack.remove(actor);
        }
    }


    @Override
    public @Nullable Collectible peek() {
        if(getSize() != 0){
          return inBackpack.get(getSize()-1);
        }
        else {
            return null;
        }
    }

    @Override
    public void shift() {
        Collections.rotate(inBackpack, 1);
    }

    @NotNull
    @Override
    public Iterator<Collectible> iterator() {
        return inBackpack.iterator();
    }
}
