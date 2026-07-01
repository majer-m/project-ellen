package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Teleport extends AbstractActor {

    private Teleport destinationTeleport;
    private int posX;
    private int posY;

    public Teleport(){
        setAnimation(new Animation("sprites/lift.png"));
    }

    public Teleport getDestination(){
    return destinationTeleport;
    }

    public Teleport setDestination(Teleport destinationTeleport){
    this.destinationTeleport = destinationTeleport;
    return this.destinationTeleport;
    }

    public Teleport teleportPlayer(Player player){

        player.setPosition(destinationTeleport.getPosX(), destinationTeleport.getPosY());
        return destinationTeleport;
    }

}
