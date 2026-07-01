package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Cooler extends AbstractActor implements Switchable{

private boolean runningCooler;
private  Reactor reactor;
private Animation coolerAnimationCooler;

public Cooler(Reactor reactor){
    this.reactor = reactor;
    runningCooler = false;
    coolerAnimationCooler = new Animation("sprites/fan.png",32, 32, 0.2f);
    setAnimation(coolerAnimationCooler);
    coolerAnimationCooler.pause();
}

    public Reactor getReactor() {
        return reactor;
    }


    @Override
    public void turnOn(){
        this.runningCooler = true;
        coolerAnimationCooler.play();
    }
    @Override
    public void turnOff(){
        this.runningCooler = false;
        coolerAnimationCooler.pause();
    }
    @Override
    public boolean isOn(){
        return this.runningCooler;
    }

    public void coolReactor(){
        if(reactor == null){
          return;
        } else if (runningCooler) {
            this.reactor.decreaseTemperature(1);
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene){
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::coolReactor)).scheduleFor(this);


    }

}
