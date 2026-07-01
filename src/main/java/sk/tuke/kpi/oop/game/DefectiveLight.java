package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;


public class DefectiveLight extends Light implements Repairable{

    private boolean repaired;
    private Disposable disposableLight;

    public DefectiveLight(){
        super();
        this.repaired = false;
    }

    public void blink(){
        int min = 0;
        int max = 20;
        int random = (int)(Math.random() * (min + max +1)+ min);

        if(random == 1){
            super.toggle();
        }
    }



    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        this.disposableLight = new Loop<>(new Invoke<>(this::blink)).scheduleFor(this);
    }

    public void change(){
        repaired = false;
    }


    @Override
    public boolean repair() {
        if (!repaired && disposableLight != null) {
            disposableLight.dispose();
            repaired = true;
        } else {

            return false;
        }
        this.disposableLight = new ActionSequence<>(new Wait<>(10), new Invoke<>(this::change),new Loop<>(new Invoke<>(this::blink))).scheduleFor(this);
        return true;
    }
}
