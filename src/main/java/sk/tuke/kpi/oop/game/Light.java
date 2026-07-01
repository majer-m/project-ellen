package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends AbstractActor implements Switchable, EnergyConsumer{
    private boolean isOn;
    private boolean power;
    private Animation onAnimation;
    private Animation offAnimation;

    public Light(){
        this.offAnimation = new Animation("sprites/light_off.png");
        this.onAnimation = new Animation("sprites/light_on.png");
        setAnimation(offAnimation);
        this.power = false;
        this.isOn = false;
    }


    public void toggle() {
        isOn = !isOn;
        updateAnimationLight();
    }

    @Override
    public void turnOn(){
        this.isOn = true;
        updateAnimationLight();
    }
    @Override
    public void turnOff(){
        this.isOn = false;
        updateAnimationLight();
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public void setPowered(boolean powered){
        this.power = powered;
        updateAnimationLight();
    }

    public void updateAnimationLight(){
        if(isOn && power){
                setAnimation(onAnimation);
            } else {
                setAnimation(offAnimation);
        }

    }
}
