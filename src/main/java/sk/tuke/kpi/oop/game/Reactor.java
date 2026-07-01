package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.actions.PerpetualReactorHeating;

import java.util.HashSet;
import java.util.Set;


public class Reactor extends AbstractActor implements Switchable, Repairable{


    private Set<EnergyConsumer> devices;
    private int temperature;
    private int damage;
    private boolean isOn;
    private Animation normalAnimation;
    private Animation offAnimation;
    private Animation hotReactorAnimation;
    private Animation brokenAnimation;


    public Reactor() {
        this.damage = 0;
        this.temperature = 0;
        this.isOn = false;
        this.normalAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        this.offAnimation = new Animation("sprites/reactor.png");
        this.hotReactorAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.05f, Animation.PlayMode.LOOP_PINGPONG);
        this.brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(offAnimation);
        devices = new HashSet<>();
    }


    public int getTemperature() {
        return this.temperature;
    }

    public int getDamage() {
        return this.damage;
    }

    public void increaseTemperature(int increase) {
        if(this.isOn) {
            if (increase < 0) {
                return;
            }

            if (this.damage < 33) {
                temperature = temperature + increase;
                if(temperature > 2000) {
                    damage = (temperature - 2000) / 40;
                }
            } else if (damage <= 66) {
                temperature = temperature +(increase + increase /2);
                damage = ((temperature - 2000)) / 40;
            } else if (damage < 100) {
                temperature = temperature + increase * 2;
                damage = ((temperature - 2000)) / 40;
            }
            if (temperature >= 6000) {
                damage = 100;
                updateAnimation();
                return;
            }
            updateAnimation();
        }
    }


    public void decreaseTemperature(int decrement){
        if(this.isOn) {
            if (decrement < 0) {
                return;
            }

            if (this.damage == 100) {
                updateAnimation();
                return;
            }

            if (temperature >= 0){
                if (this.damage >= 50) {
                    this.temperature = this.temperature - (decrement / 2);
                } else {
                    this.temperature = this.temperature - decrement;
                }
            updateAnimation();
            }
        }
    }

    private void updateAnimation(){

        if(this.temperature <= 4000){
            setAnimation(this.normalAnimation);

        }
        else{
            setAnimation(this.hotReactorAnimation);

        }

        if (this.temperature >= 6000) {
            this.isOn = false;
            setAnimation(this.brokenAnimation);
            for (EnergyConsumer device : devices) {
                device.setPowered(false);
            }
        }

    }

    @Override
    public boolean repair(){
        if((damage > 0) && (damage < 100)){
            this.temperature = ((damage - 50)* 40) + 2000;
            this.damage = Math.max(0, damage - 50);
            return true;
        }
        return false;
    }

    public boolean extinguish(){
        if((damage > 0) && (damage < 100)){
            this.temperature = 4000;
            return true;
        }
        return false;
    }
    @Override
    public void turnOn(){

        this.isOn = true;
        for (EnergyConsumer device : devices) {
            device.setPowered(true);
        }
        updateAnimation();
    }
    @Override
    public void turnOff(){

        this.isOn = false;
        if(damage != 100) {
            setAnimation(offAnimation);
        }
        for (EnergyConsumer device : devices) {
            device.setPowered(false);
        }
    }
    @Override
    public boolean isOn() {
        return this.isOn;
    }

    public void addDevice(@NotNull EnergyConsumer lightDevice){
            this.devices.add(lightDevice);
            lightDevice.setPowered(isOn);
    }
    public void removeDevice(@NotNull EnergyConsumer lightDevice){
        lightDevice.setPowered(false);
        this.devices.remove(lightDevice);
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new PerpetualReactorHeating(1).scheduleFor(this);
    }
}
