package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class TimeBomb extends AbstractActor {

    private float time;
    private boolean isActivated;
    private Animation activeBomb;
    private Animation explodedBomb;


    public TimeBomb(float time){
    isActivated = false;
    this.time = time;
    Animation normalBomb = new Animation("sprites/bomb.png");
    activeBomb = new Animation("sprites/bomb_activated.png", 16, 16, 0.2f);
    explodedBomb = new Animation("sprites/small_explosion.png", 64, 32, 0.1f, Animation.PlayMode.ONCE);
    setAnimation(normalBomb);

    }

    public boolean isActivated(){
        return isActivated;
    }

    public void activate(){

        isActivated = true;
        setAnimation(activeBomb);
        new ActionSequence<>(
            new Wait<>(this.time),new Invoke<Actor>(this::explodedBomb),new Invoke<Actor>(this::remove)).scheduleFor(this);

    }

    public void explodedBomb(){
        setAnimation(explodedBomb);
    }

    private void remove(){
        if(getScene() != null) {
            getScene().removeActor(this);
        }

    }

}
