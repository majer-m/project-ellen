package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Helicopter extends AbstractActor {

    private int newPosX;
    private int newPosY;

    public Helicopter(){
        Animation heli = new Animation("sprites/heli.png", 64, 64, 0.2f, Animation.PlayMode.LOOP);
        setAnimation(heli);
        newPosX = 0;
        newPosY = 0;
    }

    public void searchAndDestroy(){

    new Loop<>(new Invoke<Actor>(this::searchPlayer)).scheduleFor(this);

    }

    private void searchPlayer() {
        Player CurrActor = getScene().getLastActorByType(Player.class);
        newPosX = getPosX();
        newPosY = getPosY();

        if (newPosX < CurrActor.getPosX()) {
            newPosX = newPosX +1;
        }else {
            newPosX = newPosX -1;
        }

        if (newPosY < CurrActor.getPosY()) {
            newPosY = newPosY +1;
        }else {
            newPosY = newPosY -1;
        }
        setPosition(newPosX, newPosY);
        destroy();
    }

    private void destroy(){
        Player CurrActor = getScene().getLastActorByType(Player.class);
        if (intersects(CurrActor)) {
            CurrActor.setEnergy(CurrActor.getEnergy()-1);
        }
    }

}
