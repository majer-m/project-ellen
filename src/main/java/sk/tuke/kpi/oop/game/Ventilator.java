package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;

public class Ventilator extends AbstractActor implements Repairable {

    private Animation ventilatorAnimation;
    private boolean damage;
    public static final Topic<Ventilator> VENTILATOR_REPAIRED = Topic.create("ventilator repaired", Ventilator.class);

    public Ventilator(){
    ventilatorAnimation = new Animation("sprites/ventilator.png", 32, 32, 0.1f);
    setAnimation(ventilatorAnimation);
    getAnimation().stop();
    damage = true;
    }

    @Override
    public boolean repair() {
        if(damage){
            damage = false;
            getAnimation().play();
            getScene().getMessageBus().publish(VENTILATOR_REPAIRED,this);
            return true;
        }
        else {
            return false;
        }
    }
}
