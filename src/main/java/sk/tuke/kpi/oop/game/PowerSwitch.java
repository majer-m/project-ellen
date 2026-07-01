package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class PowerSwitch extends AbstractActor{

    private Switchable switchable;

    public PowerSwitch(Switchable switchable)
    {
        Animation switchAnimation = new Animation("sprites/switch.png");
        this.setAnimation(switchAnimation);
        this.switchable = switchable;
    }


    public void switchOn(){
        if(switchable == null){
            return;
        }
        else {
            this.switchable.turnOn();
        }
    }

    public void switchOff(){
        if(switchable == null){
            return;
        }
        else {
            this.switchable.turnOff();
        }
    }

    public Switchable getDevice(){
        return this.switchable;
    }

}



